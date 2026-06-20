package com.yaroslav.course.repository;

import com.yaroslav.course.entity.InventoryEntity;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository {
    List<InventoryEntity> findAll();
    Optional<InventoryEntity> findById(int id);
    List<InventoryEntity> findByHousingId(int housingId);
    InventoryEntity insert(InventoryEntity inventory);     // возвращает сохранённую сущность с id
    int batchInsert(java.util.Set<InventoryEntity> inventories);
    boolean updateInventory(InventoryEntity inventory);
    boolean deleteById(int id);
}
