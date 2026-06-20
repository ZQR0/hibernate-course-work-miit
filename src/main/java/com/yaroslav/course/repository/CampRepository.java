package com.yaroslav.course.repository;

import com.yaroslav.course.entity.CampEntity;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface CampRepository {
    List<CampEntity> findAll();
    Optional<CampEntity> findById(Integer id);
    Optional<CampEntity> findByCampName(String campName);
    List<CampEntity> findAllCampsByLocation(String locationAddress);
    CampEntity insert(CampEntity camp);
    int batchInsert(Set<CampEntity> camps);
    boolean updateCampName(String oldName, String newName);
    boolean updateCampLocation(String campName, String newLocation);
    boolean deleteByCampName(String campName);
}
