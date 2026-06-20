package com.yaroslav.course.repository.impl;

import com.yaroslav.course.entity.GuestEntity;
import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.entity.RentEntity;
import com.yaroslav.course.entity.ServiceEntity;
import com.yaroslav.course.repository.RentRepository;
import com.yaroslav.course.util.HibernateUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class RentRepositoryImpl extends BaseRepository<RentEntity, Integer> implements RentRepository {

    public RentRepositoryImpl() {
        super(RentEntity.class);
    }

    @Override
    public Optional<RentEntity> findById(int id) {
        return this.findById(Integer.valueOf(id));
    }

    @Override
    public List<RentEntity> findAll() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest", RentEntity.class)
                    .getResultList();
        }
    }

    @Override
    public List<RentEntity> findByHousingId(int housingId) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest WHERE r.housing.id = :housingId", RentEntity.class)
                    .setParameter("housingId", housingId)
                    .getResultList();
        }
    }

    @Override
    public List<RentEntity> findByGuestId(int guestId) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest WHERE r.guest.id = :guestId", RentEntity.class)
                    .setParameter("guestId", guestId)
                    .getResultList();
        }
    }

    @Override
    public List<RentEntity> findByRentDate(LocalDate rentDate) {
        if (rentDate == null) throw new IllegalArgumentException("Rent date cannot be null");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest WHERE r.rentDate = :rentDate", RentEntity.class)
                    .setParameter("rentDate", rentDate)
                    .getResultList();
        }
    }

    @Override
    public List<RentEntity> findByLeavingDate(LocalDate leavingDate) {
        if (leavingDate == null) throw new IllegalArgumentException("Leaving date cannot be null");
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest WHERE r.leavingDate = :leavingDate", RentEntity.class)
                    .setParameter("leavingDate", leavingDate)
                    .getResultList();
        }
    }

    @Override
    public List<RentEntity> findByPayed(boolean payed) {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            return em.createQuery("SELECT r FROM RentEntity r LEFT JOIN FETCH r.housing LEFT JOIN FETCH r.guest WHERE r.payed = :payed", RentEntity.class)
                    .setParameter("payed", payed)
                    .getResultList();
        }
    }

    @Override
    public RentEntity insert(RentEntity rent) {
        if (rent == null) throw new IllegalArgumentException("Rent cannot be null");
        return this.save(rent);
    }

    @Override
    public int batchInsert(Set<RentEntity> rents) {
        if (rents == null) throw new IllegalArgumentException("Rents set cannot be null");
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            for (RentEntity rent : rents) {
                em.persist(rent);
            }
            transaction.commit();
            return rents.size();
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
    public boolean updateRent(RentEntity rent) {
        if (rent == null) throw new IllegalArgumentException("Rent cannot be null");
        return this.update(rent) != null;
    }

    @Override
    public boolean deleteById(int id) {
        return this.deleteById(Integer.valueOf(id));
    }

    @Override
    public boolean rentHouse(int housingId, String guestPassportSeries, String guestPassportNumber,
                             LocalDate rentDate, LocalDate leavingDate) {
        if (guestPassportSeries == null || guestPassportSeries.isBlank() ||
            guestPassportNumber == null || guestPassportNumber.isBlank()) {
            throw new IllegalArgumentException("Passport details cannot be null or blank");
        }
        if (rentDate == null || leavingDate == null) {
            throw new IllegalArgumentException("Rent and leaving dates cannot be null");
        }

        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();

            HousingEntity housing = em.find(HousingEntity.class, housingId);
            if (housing == null || Boolean.TRUE.equals(housing.getBusyness())) {
                transaction.rollback();
                return false;
            }

            GuestEntity guest = em.createQuery(
                    "SELECT g FROM GuestEntity g WHERE g.passportSeries = :series AND g.passportNumber = :number", GuestEntity.class)
                    .setParameter("series", guestPassportSeries)
                    .setParameter("number", guestPassportNumber)
                    .getResultStream().findFirst().orElse(null);

            if (guest == null) {
                transaction.rollback();
                return false;
            }

            RentEntity rent = new RentEntity(housing, guest, calculateRentPrice(housing), rentDate, leavingDate, false);
            em.persist(rent);

            housing.setBusyness(true);
            em.merge(housing);

            transaction.commit();
            return true;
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
    public boolean payRent(int rentId, String guestPassportSeries, String guestPassportNumber) {
        if (guestPassportSeries == null || guestPassportSeries.isBlank() ||
            guestPassportNumber == null || guestPassportNumber.isBlank()) {
            throw new IllegalArgumentException("Passport details cannot be null or blank");
        }

        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();
            RentEntity rent = em.find(RentEntity.class, rentId);
            if (rent == null) {
                transaction.rollback();
                return false;
            }

            GuestEntity guest = rent.getGuest();
            if (guest == null ||
                    !String.valueOf(guest.getPassportSeries()).equals(guestPassportSeries) ||
                    !String.valueOf(guest.getPassportNumber()).equals(guestPassportNumber)) {
                transaction.rollback();
                return false;
            }

            rent.setPayed(true);
            em.merge(rent);

            transaction.commit();
            return true;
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
    public BigDecimal totalSumOfRents() {
        try (EntityManager em = HibernateUtils.createEntityManager()) {
            BigDecimal result = em.createQuery("SELECT SUM(r.housing.price) FROM RentEntity r WHERE r.payed = true", BigDecimal.class)
                    .getSingleResult();
            return result != null ? result : BigDecimal.ZERO;
        }
    }

    @Override
    public boolean addServicesToRent(int housingId, int rentId) {
        return true; // Stub as requested
    }

    @Override
    public boolean finishRent(int rentId, String guestPassportSeries, String guestPassportNumber) {
        if (guestPassportSeries == null || guestPassportSeries.isBlank() ||
            guestPassportNumber == null || guestPassportNumber.isBlank()) {
            throw new IllegalArgumentException("Passport details cannot be null or blank");
        }

        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();
        try {
            transaction.begin();

            RentEntity rent = em.find(RentEntity.class, rentId);
            if (rent == null) {
                transaction.rollback();
                return false;
            }

            GuestEntity guest = rent.getGuest();
            if (guest == null ||
                !String.valueOf(guest.getPassportSeries()).equals(guestPassportSeries) ||
                !String.valueOf(guest.getPassportNumber()).equals(guestPassportNumber)) {
                transaction.rollback();
                return false;
            }

            HousingEntity housing = rent.getHousing();
            if (housing != null && Boolean.TRUE.equals(housing.getBusyness())) {
                housing.setBusyness(false);
                em.merge(housing);
            }

            transaction.commit();
            return true;
        } catch (Exception ex) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw ex;
        } finally {
            em.close();
        }
    }

    private static BigDecimal calculateRentPrice(HousingEntity housing) {
        BigDecimal housingPrice = housing.getPrice() != null ? housing.getPrice() : BigDecimal.ZERO;
        BigDecimal servicesPrice = housing.getServices().stream()
                .map(ServiceEntity::getPrice)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return housingPrice.add(servicesPrice);
    }
}
