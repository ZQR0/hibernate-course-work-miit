package com.yaroslav.course.repository;

import com.yaroslav.course.entity.HousingEntity;

import java.util.List;
import java.util.Optional;

public interface HousingRepository {
    List<HousingEntity> findAll();
    Optional<HousingEntity> findById(Integer id);
    List<HousingEntity> findByCampId(int campId);
    List<HousingEntity> findByCampName(String campName);
    List<HousingEntity> findByHousingType(String housingType);
    List<HousingEntity> findByCondition(String condition);
    List<HousingEntity> findByBusyness(boolean busyness);
    HousingEntity insert(HousingEntity housing);
    int batchInsert(java.util.Set<HousingEntity> housings);
    boolean updateHousing(HousingEntity housing);
    boolean deleteById(int id);
    List<String> topThreeMostPopularHousingTypes();
    long countAvailableHousingInCamp(int campId);
}
