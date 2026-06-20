package com.yaroslav.course.service;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface RentService {
    void findAll();
    void findById(int id);
    void findByHousingId(int housingId);
    void findByGuestId(int guestId);
    void findByRentDate(LocalDate rentDate);
    void findByLeavingDate(LocalDate leavingDate);
    void findByPayed(boolean payed);
    boolean create(int housingId, int guestId, BigDecimal price, LocalDate rentDate, LocalDate leavingDate, boolean payed);
    boolean deleteById(int id);
    boolean rentHouse(int housingId, String guestPassportSeries, String guestPassportNumber,
                      LocalDate rentDate, LocalDate leavingDate);
    boolean payRent(int rentId, String guestPassportSeries, String guestPassportNumber);
    BigDecimal totalSumOfRents();
    boolean finishRent(int rentId, String guestPassportSeries, String guestPassportNumber);
}
