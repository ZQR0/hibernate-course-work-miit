package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.GuestEntity;
import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.entity.RentEntity;
import com.yaroslav.course.repository.GuestRepository;
import com.yaroslav.course.repository.HousingRepository;
import com.yaroslav.course.repository.RentRepository;
import com.yaroslav.course.repository.impl.GuestRepositoryImpl;
import com.yaroslav.course.repository.impl.HousingRepositoryImpl;
import com.yaroslav.course.repository.impl.RentRepositoryImpl;
import com.yaroslav.course.service.RentService;
import jakarta.transaction.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class RentServiceImpl implements RentService {

    private static final String COLUMNS = "  ID  Жилье  Гость  Дата заезда  Дата выезда  Оплата  ";
    private static final String PATTERN = "%-5s %-20s %-20s %-15s %-15s %-10s%n";

    private final RentRepository rentRepository = new RentRepositoryImpl();
    private final HousingRepository housingRepository = new HousingRepositoryImpl();
    private final GuestRepository guestRepository = new GuestRepositoryImpl();

    @Override
    public void findAll() {
        System.out.println(COLUMNS);
        this.rentRepository.findAll().forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    public void findById(int id) {
        RentEntity rent = this.rentRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Аренда с Id %s не найдена", id)));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
            rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed());
    }

    @Override
    public void findByHousingId(int housingId) {
        System.out.println(COLUMNS);
        this.rentRepository.findByHousingId(housingId).forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    public void findByGuestId(int guestId) {
        System.out.println(COLUMNS);
        this.rentRepository.findByGuestId(guestId).forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    public void findByRentDate(LocalDate rentDate) {
        System.out.println(COLUMNS);
        this.rentRepository.findByRentDate(rentDate).forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    public void findByLeavingDate(LocalDate leavingDate) {
        System.out.println(COLUMNS);
        this.rentRepository.findByLeavingDate(leavingDate).forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    public void findByPayed(boolean payed) {
        System.out.println(COLUMNS);
        this.rentRepository.findByPayed(payed).forEach(rent ->
            System.out.printf(PATTERN, rent.getId(), rent.getHousing().getHousingType(),
                rent.getGuest().getLastName(), rent.getRentDate(), rent.getLeavingDate(), rent.getPayed())
        );
    }

    @Override
    @Transactional
    public boolean create(int housingId, int guestId, BigDecimal price, LocalDate rentDate, LocalDate leavingDate, boolean payed) {
        HousingEntity housing = this.housingRepository.findById(housingId)
                .orElseThrow(() -> new NullPointerException(String.format("Жилье с Id %s не найдено", housingId)));
        GuestEntity guest = this.guestRepository.findById(guestId)
                .orElseThrow(() -> new NullPointerException(String.format("Гость с Id %s не найден", guestId)));

        RentEntity rent = new RentEntity(housing, guest, price, rentDate, leavingDate, payed);
        RentEntity saved = this.rentRepository.insert(rent);

        return saved.getRentDate().equals(rentDate);
    }

    @Override
    public boolean deleteById(int id) {
        return this.rentRepository.deleteById(id);
    }

    @Override
    public boolean rentHouse(int housingId, String guestPassportSeries, String guestPassportNumber,
                             LocalDate rentDate, LocalDate leavingDate) {
        return this.rentRepository.rentHouse(housingId, guestPassportSeries, guestPassportNumber, rentDate, leavingDate);
    }

    @Override
    public boolean payRent(int rentId, String guestPassportSeries, String guestPassportNumber) {
        return this.rentRepository.payRent(rentId, guestPassportSeries, guestPassportNumber);
    }

    @Override
    public BigDecimal totalSumOfRents() {
        BigDecimal total = this.rentRepository.totalSumOfRents();
        System.out.println("Общая сумма всех оплаченных аренд: " + total);
        return total;
    }

    @Override
    public boolean finishRent(int rentId, String guestPassportSeries, String guestPassportNumber) {
        boolean result = this.rentRepository.finishRent(rentId, guestPassportSeries, guestPassportNumber);
        System.out.println("Аренда завершена: " + result);
        return result;
    }
}
