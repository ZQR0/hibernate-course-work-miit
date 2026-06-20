package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.CampEntity;
import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.repository.CampRepository;
import com.yaroslav.course.repository.HousingRepository;
import com.yaroslav.course.repository.impl.CampRepositoryImpl;
import com.yaroslav.course.repository.impl.HousingRepositoryImpl;
import com.yaroslav.course.service.HousingService;

import java.math.BigDecimal;
import java.util.List;

public class HousingServiceImpl implements HousingService {

    private static final String COLUMNS = "  ID  Лагерь  Комфорт  Цена  Тип  Занятость  ";
    private static final String PATTERN = "%-5s %-20s %-10s %-15s %-20s %-10s%n";

    private final HousingRepository housingRepository = new HousingRepositoryImpl();
    private final CampRepository campRepository = new CampRepositoryImpl();

    @Override
    public void findAll() {
        System.out.println(COLUMNS);
        this.housingRepository.findAll().forEach(housing ->
            System.out.printf(PATTERN, housing.getId(), housing.getCamp().getCampName(),
                housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness())
        );
    }

    @Override
    public void findById(Integer id) {
        HousingEntity housing = this.housingRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Жилье с Id %s не найдено", id)));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, housing.getId(), "Заглушка",
            housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness());
    }

    @Override
    public void findByCampId(Integer id) {
        System.out.println(COLUMNS);
        this.housingRepository.findByCampId(id).forEach(housing ->
            System.out.printf(PATTERN, housing.getId(), housing.getCamp().getCampName(),
                housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness())
        );
    }

    @Override
    public void findByHousingType(String housingType) {
        System.out.println(COLUMNS);
        this.housingRepository.findByHousingType(housingType).forEach(housing ->
            System.out.printf(PATTERN, housing.getId(), housing.getCamp().getCampName(),
                housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness())
        );
    }

    @Override
    public void findByCondition(String condition) {
        System.out.println(COLUMNS);
        this.housingRepository.findByCondition(condition).forEach(housing ->
            System.out.printf(PATTERN, housing.getId(), housing.getCamp().getCampName(),
                housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness())
        );
    }

    @Override
    public void findByBusiness(boolean busyness) {
        System.out.println(COLUMNS);
        this.housingRepository.findByBusyness(busyness).forEach(housing ->
            System.out.printf(PATTERN, housing.getId(), housing.getCamp().getCampName(),
                housing.getComfortLevel(), housing.getPrice(), housing.getHousingType(), housing.getBusyness())
        );
    }

    @Override
    public boolean create(String campName, Short comfortLevel, BigDecimal price, String housingType, String condition, boolean busyness) {
        CampEntity camp = this.campRepository.findByCampName(campName)
                .orElseThrow(() -> new NullPointerException(String.format("Лагерь с названием %s не найден", campName)));

        HousingEntity housing = new HousingEntity(camp, comfortLevel, price, housingType, condition, busyness);
        HousingEntity saved = this.housingRepository.insert(housing);

        return saved.getHousingType().equals(housingType) && saved.getPrice().equals(price);
    }

    @Override
    public boolean deleteById(Integer id) {
        return this.housingRepository.deleteById(id);
    }

    @Override
    public void topThreeMostPopularHousingTypes() {
        List<String> types = this.housingRepository.topThreeMostPopularHousingTypes();
        types.forEach(System.out::println);
    }

    @Override
    public long countAvailableHousingInCamp(int campId) {
        long count = this.housingRepository.countAvailableHousingInCamp(campId);
        System.out.printf("Свободное жильё в лагере (id=%d): %d%n", campId, count);
        return count;
    }
}
