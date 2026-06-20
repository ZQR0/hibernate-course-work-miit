package com.yaroslav.course.repository.impl;

import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;


import java.util.List;
import java.util.Optional;

public class BaseRepository<T, ID> {

    private final Class<T> entity;

    public BaseRepository(Class<T> entity) {
        this.entity = entity;
    }

    public List<T> findAll() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("FROM " +  this.entity.getSimpleName(), entity)
                    .getResultList();
        }
    }

    public Optional<T> findById(ID id) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return Optional.of(em.find(entity, id));
        }
    }

    public T save(T entity) {
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            em.persist(entity);
            transaction.commit();
            return entity;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    public T update(T entity) {
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            T merged = em.merge(entity);
            transaction.commit();
            return merged;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    public boolean deleteById(ID id) {
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();
            T toRemove = em.find(this.entity, id);
            if (toRemove != null) {
                em.remove(toRemove);
                transaction.commit();
                return true;
            }
            transaction.rollback();
            return false;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

}
