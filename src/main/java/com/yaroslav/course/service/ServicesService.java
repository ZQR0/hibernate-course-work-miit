package com.yaroslav.course.service;

import java.math.BigDecimal;

public interface ServicesService {
    void findAll();
    void findById(Integer id);
    void findByHousingId(int housingId);
    void findByType(String type);
    boolean create(int housingId, BigDecimal price, String type);
    boolean deleteById(int id);
}
