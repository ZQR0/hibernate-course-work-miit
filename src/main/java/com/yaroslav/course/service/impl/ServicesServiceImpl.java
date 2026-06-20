package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.entity.ServiceEntity;
import com.yaroslav.course.repository.HousingRepository;
import com.yaroslav.course.repository.ServiceRepository;
import com.yaroslav.course.repository.impl.HousingRepositoryImpl;
import com.yaroslav.course.repository.impl.ServiceRepositoryImpl;
import com.yaroslav.course.service.ServicesService;

import java.math.BigDecimal;

public class ServicesServiceImpl implements ServicesService {

    private static final String COLUMNS = "  ID  Жилье  Цена  Тип  ";
    private static final String PATTERN = "%-5s %-20s %-15s %-20s%n";

    private final ServiceRepository serviceRepository = new ServiceRepositoryImpl();
    private final HousingRepository housingRepository = new HousingRepositoryImpl();

    @Override
    public void findAll() {
        System.out.println(COLUMNS);
        this.serviceRepository.findAll().forEach(service ->
            System.out.printf(PATTERN, service.getId(), service.getHousing().getHousingType(),
                service.getPrice(), service.getType())
        );
    }

    @Override
    public void findById(Integer id) {
        ServiceEntity service = this.serviceRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Услуга с Id %s не найдена", id)));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, service.getId(), service.getHousing().getHousingType(),
            service.getPrice(), service.getType());
    }

    @Override
    public void findByHousingId(int housingId) {
        System.out.println(COLUMNS);
        this.serviceRepository.findByHousingId(housingId).forEach(service ->
            System.out.printf(PATTERN, service.getId(), service.getHousing().getHousingType(),
                service.getPrice(), service.getType())
        );
    }

    @Override
    public void findByType(String type) {
        System.out.println(COLUMNS);
        this.serviceRepository.findByType(type).forEach(service ->
            System.out.printf(PATTERN, service.getId(), service.getHousing().getHousingType(),
                service.getPrice(), service.getType())
        );
    }

    @Override
    public boolean create(int housingId, BigDecimal price, String type) {
        HousingEntity housing = this.housingRepository.findById(housingId)
                .orElseThrow(() -> new NullPointerException(String.format("Жилье с Id %s не найдено", housingId)));

        ServiceEntity service = new ServiceEntity(housing, price, type);
        ServiceEntity saved = this.serviceRepository.insert(service);

        return saved.getType().equals(type) && saved.getPrice().equals(price);
    }

    @Override
    public boolean deleteById(int id) {
        return this.serviceRepository.deleteById(id);
    }
}
