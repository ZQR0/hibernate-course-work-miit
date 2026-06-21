package com.yaroslav.course.repository.impl;


import com.yaroslav.course.entity.CampEntity;
import com.yaroslav.course.repository.CampRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class CampRepositoryImpl extends BaseRepository<CampEntity, Integer> implements CampRepository {


    public CampRepositoryImpl() {
        super(CampEntity.class);
    }

    @Override
    public Optional<CampEntity> findByCampName(String campName) {
        if (campName == null || campName.isBlank()) throw new IllegalArgumentException("Invalid camp name provided");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            List<CampEntity> list = em.createQuery("SELECT c FROM CampEntity c WHERE c.campName = :campName", CampEntity.class)
                    .setParameter("campName", campName).getResultList();
            return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
        }
    }

    @Override
    public List<CampEntity> findAllCampsByLocation(String locationAddress) {
        if (locationAddress == null || locationAddress.isBlank()) throw new IllegalArgumentException("Invalid location address provided");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT c FROM CampEntity c " +
                                    "WHERE c.locationAddress = :locationAddress " +
                                    "ORDER BY c.campName ASC",
                            CampEntity.class)
                    .setParameter("locationAddress", locationAddress)
                    .getResultList();
        }
    }

    @Override
    public CampEntity insert(CampEntity camp) {
        if (camp == null) throw new IllegalArgumentException("Camp cannot be null");
        return this.save(camp);
    }

    @Override
    public int batchInsert(Set<CampEntity> camps) {
        if (camps == null) throw new IllegalArgumentException("Camps set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (CampEntity camp : camps) {
                em.persist(camp);
            }
            transaction.commit();
            return camps.size();
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean updateCampName(String oldName, String newName) {
        if (oldName == null || oldName.isBlank()) throw new IllegalArgumentException("Old name cannot be null or blank");
        if (newName == null || newName.isBlank()) throw new IllegalArgumentException("New name cannot be null or blank");

        CampEntity toUpdate = this.findByCampName(oldName)
                .orElseThrow(() -> new NullPointerException("No camp found"));
        toUpdate.setCampName(newName);
        CampEntity updated = this.update(toUpdate);

        return updated.getCampName().equals(newName);
    }

    @Override
    public boolean updateCampLocation(String campName, String newLocation) {
        if (campName == null || campName.isBlank()) throw new IllegalArgumentException("Camp name cannot be null");
        if (newLocation == null || newLocation.isBlank()) throw new IllegalArgumentException("Camp location cannot be null");

        CampEntity toUpdate = this.findByCampName(campName)
                .orElseThrow(() -> new NullPointerException("No camp found"));
        CampEntity updated = this.update(toUpdate);

        return updated.getLocationAddress().equals(newLocation);
    }

    @Override
    public boolean deleteByCampName(String campName) {
        if (campName == null || campName.isBlank()) throw new IllegalArgumentException("Camp name cannot be null");
        CampEntity toRemove = this.findByCampName(campName)
                .orElseThrow(() -> new NullPointerException("No camp found"));
        final int id = toRemove.getId();
        return this.deleteById(id);
    }
}
