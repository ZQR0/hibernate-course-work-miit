package com.yaroslav.course.service;

import com.yaroslav.course.entity.GuestEntity;

import java.math.BigDecimal;

public interface GuestService {
    void findAll();
    void findById(Integer id);
    void findByPassportSeriesAndPassportNumber(String passportSeries, String passportNumber);
    void findByFullName(String lastName, String firstName, String patronymic);
    boolean create(String lastName, String firstName, String patronymic, String passportSeries, String passportNumber, BigDecimal balance);
    boolean deleteById(int id);
}
