package com.yaroslav.course.repository;

import com.yaroslav.course.entity.GuestEntity;

import java.util.List;
import java.util.Optional;

public interface GuestRepository {
    List<GuestEntity> findAll();
    Optional<GuestEntity> findById(Integer id);
    Optional<GuestEntity> findByPassportSeriesAndPassportNumber(String passportSeries, String passportNumber);
    List<GuestEntity> findAllByFullName(String lastName, String firstName, String patronymic);
    GuestEntity insert(GuestEntity guest);                 // возвращает сохранённую сущность с id
    int batchInsert(java.util.Set<GuestEntity> guests);
    boolean updateGuest(GuestEntity guest);
    boolean deleteById(int id);
}