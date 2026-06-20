package com.yaroslav.course.repository.impl;

import com.yaroslav.course.entity.InventoryEntity;
import com.yaroslav.course.repository.InventoryRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class InventoryRepositoryImpl extends BaseRepository<InventoryEntity, Integer> implements InventoryRepository {

    public InventoryRepositoryImpl() {
        super(InventoryEntity.class);
    }

    @Override
    public List<InventoryEntity> findAll() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT i FROM InventoryEntity i JOIN FETCH i.housing", InventoryEntity.class)
                    .getResultList();
        }
    }

    @Override
    public Optional<InventoryEntity> findById(int id) {
       try (EntityManager em = HibernateUtils.createEntityManager()) {
           return Optional.of(em.createQuery("SELECT i FROM InventoryEntity i JOIN FETCH i.housing WHERE i.id = :id", InventoryEntity.class)
                   .setParameter("id", id)
                   .getSingleResult());
       }
    }

    @Override
    public List<InventoryEntity> findByHousingId(int housingId) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT i FROM InventoryEntity i JOIN FETCH i.housing WHERE i.housing.id = :housingId", InventoryEntity.class)
                    .setParameter("housingId", housingId)
                    .getResultList();
        }
    }

    @Override
    public InventoryEntity insert(InventoryEntity inventory) {
        if (inventory == null) throw new IllegalArgumentException("Inventory cannot be null");
        return this.save(inventory);
    }

    @Override
    public int batchInsert(Set<InventoryEntity> inventories) {
        if (inventories == null) throw new IllegalArgumentException("Inventories set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (InventoryEntity inventory : inventories) {
                em.persist(inventory);
            }
            transaction.commit();
            return inventories.size();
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
    public boolean updateInventory(InventoryEntity inventory) {
        if (inventory == null) throw new IllegalArgumentException("Inventory cannot be null");
        return this.update(inventory) != null;
    }

    @Override
    public boolean deleteById(int id) {
        return this.deleteById(Integer.valueOf(id));
    }
}
