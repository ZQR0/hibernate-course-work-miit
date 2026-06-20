package com.yaroslav.course.service.impl;

import com.yaroslav.course.entity.GuestEntity;
import com.yaroslav.course.repository.GuestRepository;
import com.yaroslav.course.repository.impl.GuestRepositoryImpl;
import com.yaroslav.course.service.GuestService;

import java.math.BigDecimal;
import java.util.List;

public class GuestServiceImpl implements GuestService {

    private static final String COLUMNS = "  ID  Фамилия  Имя  Отчество  Серия  Номер  Баланс  ";
    private static final String PATTERN = "%-5s %-15s %-15s %-15s %-4s %-6s %-8s%n";

    private final GuestRepository guestRepository = new GuestRepositoryImpl();

    @Override
    public void findAll() {
        System.out.println(COLUMNS);
        this.guestRepository.findAll()
                .forEach(guest -> {
                    System.out.printf(PATTERN, guest.getId(),
                            guest.getLastName(),
                            guest.getFirstName(),
                            guest.getPatronymic(),
                            guest.getPassportSeries(),
                            guest.getPassportNumber(),
                            guest.getBalance());
                });
    }

    @Override
    public void findById(Integer id) {
        GuestEntity guest = this.guestRepository.findById(id)
                .orElseThrow(() -> new NullPointerException(String.format("Не найден гость с Id %s", id)));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, guest.getId(),
                guest.getLastName(),
                guest.getFirstName(),
                guest.getPatronymic(),
                guest.getPassportSeries(),
                guest.getPassportNumber(),
                guest.getBalance());
    }

    @Override
    public void findByPassportSeriesAndPassportNumber(String passportSeries, String passportNumber) {
        GuestEntity guest = this.guestRepository.findByPassportSeriesAndPassportNumber(passportSeries, passportNumber)
                .orElseThrow(() -> new NullPointerException("Гость с такими данными не найден"));
        System.out.println(COLUMNS);
        System.out.printf(PATTERN, guest.getId(),
                guest.getLastName(),
                guest.getFirstName(),
                guest.getPatronymic(),
                guest.getPassportSeries(),
                guest.getPassportNumber(),
                guest.getBalance());
    }

    @Override
    public void findByFullName(String lastName, String firstName, String patronymic) {
        List<GuestEntity> guests = this.guestRepository.findAllByFullName(lastName, firstName, patronymic);
        System.out.println(COLUMNS);
        guests.forEach(guest -> {
            System.out.printf(PATTERN, guest.getId(),
                    guest.getLastName(),
                    guest.getFirstName(),
                    guest.getPatronymic(),
                    guest.getPassportSeries(),
                    guest.getPassportNumber(),
                    guest.getBalance());
        });
    }

    @Override
    public boolean create(String lastName, String firstName, String patronymic, String passportSeries, String passportNumber, BigDecimal balance) {
        GuestEntity newGuest = new GuestEntity(lastName, firstName, patronymic, passportSeries, passportNumber, balance);
        GuestEntity saved = this.guestRepository.insert(newGuest);
        return newGuest.getFirstName().equals(firstName);
    }

    @Override
    public boolean deleteById(int id) {
        return this.guestRepository.deleteById(id);
    }
}
