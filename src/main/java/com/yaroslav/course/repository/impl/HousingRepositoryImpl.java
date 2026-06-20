package com.yaroslav.course.repository.impl;

import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.repository.HousingRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class HousingRepositoryImpl extends BaseRepository<HousingEntity, Integer> implements HousingRepository {

    public HousingRepositoryImpl() {
        super(HousingEntity.class);
    }

    @Override
    public List<HousingEntity> findAll() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp", HousingEntity.class)
                    .getResultList();
        }
    }

    @Override
    public List<HousingEntity> findByCampId(int campId) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp WHERE h.camp.id = :campId", HousingEntity.class)
                    .setParameter("campId", campId)
                    .getResultList();
        }
    }

    @Override
    public List<HousingEntity> findByCampName(String campName) {
        if (campName == null || campName.isBlank()) throw new IllegalArgumentException("Camp name cannot be null or blank");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp WHERE h.camp.campName = :campName", HousingEntity.class)
                    .setParameter("campName", campName)
                    .getResultList();
        }
    }

    @Override
    public List<HousingEntity> findByHousingType(String housingType) {
        if (housingType == null || housingType.isBlank()) throw new IllegalArgumentException("Housing type cannot be null or blank");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp WHERE h.housingType = :housingType", HousingEntity.class)
                    .setParameter("housingType", housingType)
                    .getResultList();
        }
    }

    @Override
    public List<HousingEntity> findByCondition(String condition) {
        if (condition == null || condition.isBlank()) throw new IllegalArgumentException("Condition cannot be null or blank");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp WHERE h.condition = :condition", HousingEntity.class)
                    .setParameter("condition", condition)
                    .getResultList();
        }
    }

    @Override
    public List<HousingEntity> findByBusyness(boolean busyness) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h FROM HousingEntity h JOIN FETCH h.camp WHERE h.busyness = :busyness", HousingEntity.class)
                    .setParameter("busyness", busyness)
                    .getResultList();
        }
    }

    @Override
    public List<String> topThreeMostPopularHousingTypes() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT h.housingType FROM HousingEntity h GROUP BY h.housingType ORDER BY COUNT(h) DESC", String.class)
                    .setMaxResults(3)
                    .getResultList();
        }
    }

    @Override
    public HousingEntity insert(HousingEntity housing) {
        if (housing == null) throw new IllegalArgumentException("Housing cannot be null");
        return this.save(housing);
    }

    @Override
    public int batchInsert(Set<HousingEntity> housings) {
        if (housings == null) throw new IllegalArgumentException("Housings set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (HousingEntity housing : housings) {
                em.persist(housing);
            }
            transaction.commit();
            return housings.size();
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
    public boolean updateHousing(HousingEntity housing) {
        if (housing == null) throw new IllegalArgumentException("Housing cannot be null");
        return this.update(housing) != null;
    }

    @Override
    public boolean deleteById(int id) {
        return this.deleteById(Integer.valueOf(id));
    }

    @Override
    public long countAvailableHousingInCamp(int campId) {
        if (campId <= 0) throw new IllegalArgumentException("Camp id must be positive");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            Long count = em.createQuery(
                    "SELECT COUNT(h) FROM HousingEntity h WHERE h.camp.id = :campId AND h.busyness = false",
                    Long.class)
                    .setParameter("campId", campId)
                    .getSingleResult();
            return count != null ? count : 0L;
        }
    }
}
