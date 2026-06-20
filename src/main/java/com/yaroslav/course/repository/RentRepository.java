package com.yaroslav.course.repository;

import com.yaroslav.course.entity.RentEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RentRepository {
    List<RentEntity> findAll();
    Optional<RentEntity> findById(int id);
    List<RentEntity> findByHousingId(int housingId);
    List<RentEntity> findByGuestId(int guestId);
    List<RentEntity> findByRentDate(LocalDate rentDate);
    List<RentEntity> findByLeavingDate(LocalDate leavingDate);
    List<RentEntity> findByPayed(boolean payed);
    RentEntity insert(RentEntity rent);                    // возвращает сохранённую сущность с id
    int batchInsert(java.util.Set<RentEntity> rents);
    boolean updateRent(RentEntity rent);
    boolean deleteById(int id);

    // Бизнес-методы
    boolean rentHouse(int housingId, String guestPassportSeries, String guestPassportNumber,
                      LocalDate rentDate, LocalDate leavingDate);
    boolean payRent(int rentId, String guestPassportSeries, String guestPassportNumber);
    BigDecimal totalSumOfRents();                          // сумма всех оплаченных аренд
    boolean addServicesToRent(int housingId, int rentId);  // заглушка из оригинала
    boolean finishRent(int rentId, String guestPassportSeries, String guestPassportNumber); // выселить гостя, освободить жильё
}
