package com.yaroslav.course.repository;

import com.yaroslav.course.entity.ServiceEntity;

import java.util.List;
import java.util.Optional;

public interface ServiceRepository {
    List<ServiceEntity> findAll();
    Optional<ServiceEntity> findById(Integer id);
    List<ServiceEntity> findByHousingId(int housingId);
    List<ServiceEntity> findByType(String type);
    ServiceEntity insert(ServiceEntity service);           // возвращает сохранённую сущность с id
    int batchInsert(java.util.Set<ServiceEntity> services);
    boolean updateService(ServiceEntity service);
    boolean deleteById(int id);
}
