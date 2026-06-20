package com.yaroslav.course.repository.impl;

import com.yaroslav.course.entity.GuestEntity;
import com.yaroslav.course.repository.GuestRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public class GuestRepositoryImpl extends BaseRepository<GuestEntity, Integer> implements GuestRepository {

    public GuestRepositoryImpl() {
        super(GuestEntity.class);
    }

    @Override
    public Optional<GuestEntity> findByPassportSeriesAndPassportNumber(String passportSeries, String passportNumber) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            List<GuestEntity> list = em.createQuery("SELECT g FROM GuestEntity g " +
                    "WHERE g.passportSeries = :passportSeries AND g.passportNumber = :passportNumber", GuestEntity.class)
                    .setParameter("passportSeries", passportSeries)
                    .setParameter("passportNumber", passportNumber)
                    .getResultList();

            return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
        }
    }

    @Override
    public List<GuestEntity> findAllByFullName(String lastName, String firstName, String patronymic) {
        if (lastName == null || lastName.isBlank() || firstName == null || firstName.isBlank() || patronymic == null || patronymic.isBlank()) {
            throw new IllegalArgumentException("Full name components cannot be null or blank");
        }
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT g FROM GuestEntity g WHERE g.lastName = :lastName AND g.firstName = :firstName AND g.patronymic = :patronymic", GuestEntity.class)
                    .setParameter("lastName", lastName)
                    .setParameter("firstName", firstName)
                    .setParameter("patronymic", patronymic)
                    .getResultList();
        }
    }

    @Override
    public GuestEntity insert(GuestEntity guest) {
        if (guest == null) throw new IllegalArgumentException("Guest cannot be null");
        return this.save(guest);
    }

    @Override
    public int batchInsert(Set<GuestEntity> guests) {
        if (guests == null) throw new IllegalArgumentException("Guests set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (GuestEntity guest : guests) {
                em.persist(guest);
            }
            transaction.commit();
            return guests.size();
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
    public boolean updateGuest(GuestEntity guest) {
        if (guest == null) throw new IllegalArgumentException("Guest cannot be null");
        return this.update(guest) != null;
    }

    @Override
    public boolean deleteById(int id) {
        return this.deleteById(Integer.valueOf(id));
    }
}
