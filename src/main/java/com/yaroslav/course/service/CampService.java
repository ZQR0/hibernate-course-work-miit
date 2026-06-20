package com.yaroslav.course.service;

public interface CampService {
    void findAll();
    void findById(Integer id);
    void findByCampName(String campName);
    void findAllCampsByLocation(String locationAddress);
    boolean create(String campName, String locationAddress);
    boolean updateCampName(String oldName, String newName);
    boolean updateCampLocation(String campName, String newLocation);
    boolean deleteByCampName(String campName);
}
