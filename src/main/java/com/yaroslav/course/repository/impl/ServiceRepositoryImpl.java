package com.yaroslav.course.repository.impl;

import com.yaroslav.course.entity.ServiceEntity;
import com.yaroslav.course.repository.ServiceRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class ServiceRepositoryImpl extends BaseRepository<ServiceEntity, Integer> implements ServiceRepository {

    public ServiceRepositoryImpl() {
        super(ServiceEntity.class);
    }

    @Override
    public Optional<ServiceEntity> findById(Integer id) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return Optional.of(
                    em.createQuery("SELECT s FROM ServiceEntity s JOIN FETCH s.housing WHERE s.id = :id", ServiceEntity.class)
                            .setParameter("id", id)
                            .getSingleResult()
            );
        }
    }

    @Override
    public List<ServiceEntity> findAll() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT s FROM ServiceEntity s JOIN FETCH s.housing", ServiceEntity.class)
                    .getResultList();
        }
    }

    @Override
    public List<ServiceEntity> findByHousingId(int housingId) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT s FROM ServiceEntity s JOIN FETCH s.housing WHERE s.housing.id = :housingId", ServiceEntity.class)
                    .setParameter("housingId", housingId)
                    .getResultList();
        }
    }

    @Override
    public List<ServiceEntity> findByType(String type) {
        if (type == null || type.isBlank()) throw new IllegalArgumentException("Service type cannot be null or blank");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT s FROM ServiceEntity s JOIN FETCH s.housing WHERE s.type = :type", ServiceEntity.class)
                    .setParameter("type", type)
                    .getResultList();
        }
    }

    @Override
    public ServiceEntity insert(ServiceEntity service) {
        if (service == null) throw new IllegalArgumentException("Service cannot be null");
        return this.save(service);
    }

    @Override
    public int batchInsert(Set<ServiceEntity> services) {
        if (services == null) throw new IllegalArgumentException("Services set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (ServiceEntity service : services) {
                em.persist(service);
            }
            transaction.commit();
            return services.size();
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
    public boolean updateService(ServiceEntity service) {
        if (service == null) throw new IllegalArgumentException("Service cannot be null");
        return this.update(service) != null;
    }

    @Override
    public boolean deleteById(int id) {
        return this.deleteById(Integer.valueOf(id));
    }
}
