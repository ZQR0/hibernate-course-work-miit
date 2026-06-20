package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.entity.InventoryEntity;
import com.yaroslav.course.repository.HousingRepository;
import com.yaroslav.course.repository.InventoryRepository;
import com.yaroslav.course.repository.impl.HousingRepositoryImpl;
import com.yaroslav.course.repository.impl.InventoryRepositoryImpl;
import com.yaroslav.course.service.InventoryService;

public class InventoryServiceImpl implements InventoryService {

    private static final String COLUMNS = "  ID  Жилье  Мешки  Велосипеды  Белье  ";
    private static final String PATTERN = "%-5s %-20s %-15s %-15s %-15s%n";

    private final InventoryRepository inventoryRepository = new InventoryRepositoryImpl();
    private final HousingRepository housingRepository = new HousingRepositoryImpl();

    @Override
    public void findAll() {
        System.out.println(COLUMNS);
        this.inventoryRepository.findAll().forEach(inventory ->
            System.out.printf(PATTERN, inventory.getId(), inventory.getHousing().getHousingType(),
                inventory.getSleepingBags(), inventory.getBikes(), inventory.getBedLinen())
        );
    }

    @Override
    public void findById(int id) {
        InventoryEntity inventory = this.inventoryRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Инвентарь с Id %s не найден", id)));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, inventory.getId(), inventory.getHousing().getHousingType(),
            inventory.getSleepingBags(), inventory.getBikes(), inventory.getBedLinen());
    }

    @Override
    public void findByHousingId(int housingId) {
        System.out.println(COLUMNS);
        this.inventoryRepository.findByHousingId(housingId).forEach(inventory ->
            System.out.printf(PATTERN, inventory.getId(), inventory.getHousing().getHousingType(),
                inventory.getSleepingBags(), inventory.getBikes(), inventory.getBedLinen())
        );
    }

    @Override
    public void create(int housingId, Short sleepingBags, Short bikes, Short bedLinen) {
        HousingEntity housing = this.housingRepository.findById(housingId)
                .orElseThrow(() -> new NullPointerException(String.format("Жилье с Id %s не найдено", housingId)));

        InventoryEntity inventory = new InventoryEntity(housing, sleepingBags, bikes, bedLinen);
        this.inventoryRepository.insert(inventory);
    }

    @Override
    public boolean deleteById(int id) {
        return this.inventoryRepository.deleteById(id);
    }
}
