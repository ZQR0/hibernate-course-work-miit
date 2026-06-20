package com.yaroslav.course.service;

public interface InventoryService {
    void findAll();
    void findById(int id);
    void findByHousingId(int housingId);
    void create(int housingId, Short sleepingBags, Short bikes, Short bedLinen);
    boolean deleteById(int id);

}
