package com.yaroslav.course.service;

import java.math.BigDecimal;

public interface HousingService {
    void findAll();
    void findById(Integer id);
    void findByCampId(Integer id);
    void findByHousingType(String housingType);
    void findByCondition(String condition);
    void findByBusiness(boolean busyness);
    boolean create(String campName, Short comfortLevel, BigDecimal price, String housingType, String condition, boolean busyness);
    boolean deleteById(Integer id);
    void topThreeMostPopularHousingTypes();
    long countAvailableHousingInCamp(int campId);
}
