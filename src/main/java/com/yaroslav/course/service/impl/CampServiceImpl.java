package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.CampEntity;
import com.yaroslav.course.repository.CampRepository;
import com.yaroslav.course.repository.impl.CampRepositoryImpl;
import com.yaroslav.course.service.CampService;

import java.util.List;

public class CampServiceImpl implements CampService {

    private static final String PATTERN = "%-5s %-15s %-20s%n";

    private final CampRepository campRepository = new CampRepositoryImpl();

    @Override
    public void findAll() {
        List<CampEntity> camps = this.campRepository.findAll();
        System.out.println("  ID  Название лагеря  Локация лагеря  ");
        camps
                .forEach(camp -> {
                    System.out.printf(PATTERN, camp.getId(), camp.getCampName(), camp.getLocationAddress());
                });
    }

    @Override
    public void findById(Integer id) {
        CampEntity camp = this.campRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Лагерь с Id %s не найден", id)));

        System.out.println("  ID  Название лагеря  Локация лагеря  ");
        System.out.printf(PATTERN, camp.getId(), camp.getCampName(), camp.getLocationAddress());
    }

    @Override
    public void findByCampName(String campName) {
        CampEntity camp = this.campRepository.findByCampName(campName)
                .orElseThrow(() -> new NullPointerException(String.format("Лагерь с названием %s не найден", campName)));

        System.out.println("  ID  Название лагеря  Локация лагеря  ");
        System.out.printf(PATTERN, camp.getId(), camp.getCampName(), camp.getLocationAddress());
    }

    @Override
    public void findAllCampsByLocation(String locationAddress) {
        List<CampEntity> camps = this.campRepository.findAllCampsByLocation(locationAddress);
        System.out.println("  ID  Название лагеря  Локация лагеря  ");
        camps
                .forEach(camp -> {
                    System.out.printf(PATTERN, camp.getId(), camp.getCampName(), camp.getLocationAddress());
                });
    }

    @Override
    public boolean create(String campName, String locationAddress) {
        CampEntity camp = new CampEntity(campName, locationAddress);
        CampEntity saved = this.campRepository.insert(camp);
        return saved.getCampName().equals(campName) && saved.getLocationAddress().equals(locationAddress);
    }

    @Override
    public boolean updateCampName(String oldName, String newName) {
        return this.campRepository.updateCampName(oldName, newName);
    }

    @Override
    public boolean updateCampLocation(String campName, String newLocation) {
        return this.campRepository.updateCampLocation(campName, newLocation);
    }

    @Override
    public boolean deleteByCampName(String campName) {
        return this.campRepository.deleteByCampName(campName);
    }
}
