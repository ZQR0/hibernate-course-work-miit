package com.yaroslav.course;

import com.yaroslav.course.entity.*;
import com.yaroslav.course.service.*;
import com.yaroslav.course.service.impl.*;
import com.yaroslav.course.util.HibernateUtils;
import com.yaroslav.course.util.StartupDataFiller;
import jakarta.persistence.EntityManagerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CampService campService = new CampServiceImpl();
    private static final GuestService guestService = new GuestServiceImpl();
    private static final HousingService housingService = new HousingServiceImpl();
    private static final InventoryService inventoryService = new InventoryServiceImpl();
    private static final ServicesService servicesService = new ServicesServiceImpl();
    private static final RentService rentService = new RentServiceImpl();
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

    public static void main(String[] args) {

        checkConnection();
        StartupDataFiller.seed();

        boolean exit = false;
        while (!exit) {
            printMainMenu();
            int choice = readIntChoice(0, 6);
            switch (choice) {
                case 1:
                    campMenu();
                    break;
                case 2:
                    guestMenu();
                    break;
                case 3:
                    housingMenu();
                    break;
                case 4:
                    inventoryMenu();
                    break;
                case 5:
                    servicesMenu();
                    break;
                case 6:
                    rentMenu();
                    break;
                case 0:
                    exit = true;
                    System.out.println("Выход из программы...");
                    break;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1. Лагеря");
        System.out.println("2. Гости");
        System.out.println("3. Жилье");
        System.out.println("4. Инвентарь");
        System.out.println("5. Услуги");
        System.out.println("6. Аренда");
        System.out.println("0. Выход");
        System.out.print("Выберите раздел: ");
    }

    // Camp Menu
    private static void campMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню лагерей ---");
            System.out.println("1. Показать все лагеря");
            System.out.println("2. Найти лагерь по ID");
            System.out.println("3. Найти лагерь по названию");
            System.out.println("4. Найти лагеря по расположению");
            System.out.println("5. Создать лагерь");
            System.out.println("6. Обновить название лагеря");
            System.out.println("7. Обновить расположение лагеря");
            System.out.println("8. Удалить лагерь по названию");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 8);
            switch (choice) {
                case 1:
                    campService.findAll();
                    break;
                case 2:
                    Integer campId = readInteger("Введите ID лагеря: ");
                    if (campId != null) {
                        campService.findById(campId);
                    }
                    break;
                case 3:
                    String campName = readString("Введите название лагеря: ");
                    if (campName != null) {
                        campService.findByCampName(campName);
                    }
                    break;
                case 4:
                    String location = readString("Введите расположение: ");
                    if (location != null) {
                        campService.findAllCampsByLocation(location);
                    }
                    break;
                case 5:
                    String campNameInput = readString("Введите название лагеря: ");
                    String locationInput = readString("Введите расположение: ");
                    if (campNameInput != null && locationInput != null) {
                        boolean created = campService.create(campNameInput, locationInput);
                        System.out.println("Лагерь создан: " + created);
                    }
                    break;
                case 6:
                    String oldCampName = readString("Введите текущее название лагеря: ");
                    String newCampName = readString("Введите новое название лагеря: ");
                    if (oldCampName != null && newCampName != null) {
                        boolean updated = campService.updateCampName(oldCampName, newCampName);
                        System.out.println("Название обновлено: " + updated);
                    }
                    break;
                case 7:
                    String campNameForUpdate = readString("Введите название лагеря: ");
                    String newLocationInput = readString("Введите новое расположение: ");
                    if (campNameForUpdate != null && newLocationInput != null) {
                        boolean updated = campService.updateCampLocation(campNameForUpdate, newLocationInput);
                        System.out.println("Расположение обновлено: " + updated);
                    }
                    break;
                case 8:
                    String nameToDelete = readString("Введите название лагеря для удаления: ");
                    if (nameToDelete != null) {
                        boolean deleted = campService.deleteByCampName(nameToDelete);
                        System.out.println("Лагерь удален: " + deleted);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Guest Menu
    private static void guestMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню гостей ---");
            System.out.println("1. Показать всех гостей");
            System.out.println("2. Найти гостя по ID");
            System.out.println("3. Найти гостя по паспортным данным");
            System.out.println("4. Найти гостя по полному имени");
            System.out.println("5. Создать гостя");
            System.out.println("6. Удалить гостя по ID");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 6);
            switch (choice) {
                case 1:
                    guestService.findAll();
                    break;
                case 2:
                    Integer guestId = readInteger("Введите ID гостя: ");
                    if (guestId != null) {
                        guestService.findById(guestId);
                    }
                    break;
                case 3:
                    String series = readString("Введите серию паспорта: ");
                    String number = readString("Введите номер паспорта: ");
                    if (series != null && number != null) {
                        guestService.findByPassportSeriesAndPassportNumber(series, number);
                    }
                    break;
                case 4:
                    String lastName = readString("Введите фамилию: ");
                    String firstName = readString("Введите имя: ");
                    String patronymic = readString("Введите отчество (можно пустое): ");
                    if (lastName != null && firstName != null) {
                        guestService.findByFullName(lastName, firstName, patronymic);
                    }
                    break;
                case 5:
                    String lastNameInput = readString("Введите фамилию: ");
                    String firstNameInput = readString("Введите имя: ");
                    String patronymicInput = readString("Введите отчество: ");
                    String passportSeriesInput = readString("Введите серию паспорта: ");
                    String passportNumberInput = readString("Введите номер паспорта: ");
                    BigDecimal balanceInput = readBigDecimal("Введите начальный баланс: ");
                    if (lastNameInput != null && firstNameInput != null && passportSeriesInput != null && passportNumberInput != null && balanceInput != null) {
                        boolean created = guestService.create(lastNameInput, firstNameInput, patronymicInput, passportSeriesInput, passportNumberInput, balanceInput);
                        System.out.println("Гость создан: " + created);
                    }
                    break;
                case 6:
                    Integer guestIdToDelete = readInteger("Введите ID гостя для удаления: ");
                    if (guestIdToDelete != null) {
                        boolean deleted = guestService.deleteById(guestIdToDelete);
                        System.out.println("Гость удален: " + deleted);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Housing Menu
    private static void housingMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню жилья ---");
            System.out.println("1. Показать все жилье");
            System.out.println("2. Найти жилье по ID");
            System.out.println("3. Найти жилье по ID лагеря");
            System.out.println("4. Найти жилье по типу");
            System.out.println("5. Найти жилье по состоянию");
            System.out.println("6. Найти жилье по занятости");
            System.out.println("7. Создать жилье");
            System.out.println("8. Удалить жилье по ID");
            System.out.println("9. Топ-3 популярных типа жилья");
            System.out.println("10. Подсчитать свободное жильё в лагере");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 10);
            switch (choice) {
                case 1:
                    housingService.findAll();
                    break;
                case 2:
                    Integer housingId = readInteger("Введите ID жилья: ");
                    if (housingId != null) {
                        housingService.findById(housingId);
                    }
                    break;
                case 3:
                    Integer campId = readInteger("Введите ID лагеря: ");
                    if (campId != null) {
                        housingService.findByCampId(campId);
                    }
                    break;
                case 4:
                    String type = readString("Введите тип жилья: ");
                    if (type != null) {
                        housingService.findByHousingType(type);
                    }
                    break;
                case 5:
                    String condition = readString("Введите состояние жилья: ");
                    if (condition != null) {
                        housingService.findByCondition(condition);
                    }
                    break;
                case 6:
                    Boolean busyness = readBoolean("Введите занятость (true/false): ");
                    if (busyness != null) {
                        housingService.findByBusiness(busyness);
                    }
                    break;
                case 7:
                    String campNameInput = readString("Введите название лагеря: ");
                    Short comfortLevel = readShort("Введите уровень комфорта: ");
                    BigDecimal priceInput = readBigDecimal("Введите цену: ");
                    String housingTypeInput = readString("Введите тип жилья: ");
                    String conditionInput = readString("Введите состояние: ");
                    Boolean isOccupied = readBoolean("Введите занятость (true/false): ");
                    if (campNameInput != null && comfortLevel != null && priceInput != null && housingTypeInput != null && conditionInput != null && isOccupied != null) {
                        boolean created = housingService.create(campNameInput, comfortLevel, priceInput, housingTypeInput, conditionInput, isOccupied);
                        System.out.println("Жилье создано: " + created);
                    }
                    break;
                case 8:
                    Integer housingIdToDelete = readInteger("Введите ID жилья для удаления: ");
                    if (housingIdToDelete != null) {
                        boolean deleted = housingService.deleteById(housingIdToDelete);
                        System.out.println("Жилье удалено: " + deleted);
                    }
                    break;
                case 9:
                    housingService.topThreeMostPopularHousingTypes();
                    break;
                case 10:
                    Integer campIdForCount = readInteger("Введите ID лагеря: ");
                    if (campIdForCount != null) {
                        housingService.countAvailableHousingInCamp(campIdForCount);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Inventory Menu
    private static void inventoryMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню инвентаря ---");
            System.out.println("1. Показать весь инвентарь");
            System.out.println("2. Найти инвентарь по ID");
            System.out.println("3. Найти инвентарь по ID жилья");
            System.out.println("4. Создать инвентарь для жилья");
            System.out.println("5. Удалить инвентарь по ID");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 5);
            switch (choice) {
                case 1:
                    inventoryService.findAll();
                    break;
                case 2:
                    Integer inventoryId = readInteger("Введите ID инвентаря: ");
                    if (inventoryId != null) {
                        inventoryService.findById(inventoryId);
                    }
                    break;
                case 3:
                    Integer housingId = readInteger("Введите ID жилья: ");
                    if (housingId != null) {
                        inventoryService.findByHousingId(housingId);
                    }
                    break;
                case 4:
                    Integer housingIdInput = readInteger("Введите ID жилья: ");
                    Short sleepingBagsCount = readShort("Введите количество спальных мешков: ");
                    Short bikesCount = readShort("Введите количество велосипедов: ");
                    Short bedLinenCount = readShort("Введите количество постельного белья: ");
                    if (housingIdInput != null && sleepingBagsCount != null && bikesCount != null && bedLinenCount != null) {
                         inventoryService.create(housingIdInput, sleepingBagsCount, bikesCount, bedLinenCount);
                        System.out.println("Инвентарь создан: ");
                    }
                    break;
                case 5:
                    Integer inventoryToDelete = readInteger("Введите ID инвентаря для удаления: ");
                    if (inventoryToDelete != null) {
                        boolean deleted = inventoryService.deleteById(inventoryToDelete);
                        System.out.println("Инвентарь удален: " + deleted);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Services Menu
    private static void servicesMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню услуг ---");
            System.out.println("1. Показать все услуги");
            System.out.println("2. Найти услугу по ID");
            System.out.println("3. Найти услуги по ID жилья");
            System.out.println("4. Найти услуги по типу");
            System.out.println("5. Создать услугу");
            System.out.println("6. Удалить услугу по ID");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 6);
            switch (choice) {
                case 1:
                    servicesService.findAll();
                    break;
                case 2:
                    Integer serviceId = readInteger("Введите ID услуги: ");
                    if (serviceId != null) {
                        servicesService.findById(serviceId);
                    }
                    break;
                case 3:
                    Integer housingId = readInteger("Введите ID жилья: ");
                    if (housingId != null) {
                        servicesService.findByHousingId(housingId);
                    }
                    break;
                case 4:
                    String type = readString("Введите тип услуги: ");
                    if (type != null) {
                        servicesService.findByType(type);
                    }
                    break;
                case 5:
                    Integer housingIdForService = readInteger("Введите ID жилья: ");
                    BigDecimal servicePrice = readBigDecimal("Введите цену услуги: ");
                    String serviceType = readString("Введите тип услуги: ");
                    if (housingIdForService != null && servicePrice != null && serviceType != null) {
                        boolean created = servicesService.create(housingIdForService, servicePrice, serviceType);
                        System.out.println("Услуга создана: " + created);
                    }
                    break;
                case 6:
                    Integer serviceIdToDelete = readInteger("Введите ID услуги для удаления: ");
                    if (serviceIdToDelete != null) {
                        boolean deleted = servicesService.deleteById(serviceIdToDelete);
                        System.out.println("Услуга удалена: " + deleted);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Rent Menu
    private static void rentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n--- Меню аренды ---");
            System.out.println("1. Показать все аренды");
            System.out.println("2. Найти аренду по ID");
            System.out.println("3. Найти аренды по ID жилья");
            System.out.println("4. Найти аренды по ID гостя");
            System.out.println("5. Найти аренды по дате заезда");
            System.out.println("6. Найти аренды по дате выезда");
            System.out.println("7. Найти аренды по оплате");
            System.out.println("8. Создать аренду");
            System.out.println("9. Удалить аренду по ID");
            System.out.println("10. Арендовать жилье (по паспорту гостя)");
            System.out.println("11. Оплатить аренду");
            System.out.println("12. Общая сумма всех аренд");
            System.out.println("13. Завершить аренду (выселить гостя)");
            System.out.println("0. Назад");
            System.out.print("Выберите действие: ");
            int choice = readIntChoice(0, 13);
            switch (choice) {
                case 1:
                    rentService.findAll();
                    break;
                case 2:
                    Integer rentId = readInteger("Введите ID аренды: ");
                    if (rentId != null) {
                        rentService.findById(rentId);
                    }
                    break;
                case 3:
                    Integer housingId = readInteger("Введите ID жилья: ");
                    if (housingId != null) {
                        rentService.findByHousingId(housingId);
                    }
                    break;
                case 4:
                    Integer guestId = readInteger("Введите ID гостя: ");
                    if (guestId != null) {
                        rentService.findByGuestId(guestId);
                    }
                    break;
                case 5:
                    LocalDate rentDate = readLocalDate("Введите дату заезда (YYYY-MM-DD): ");
                    if (rentDate != null) {
                        rentService.findByRentDate(rentDate);
                    }
                    break;
                case 6:
                    LocalDate leavingDate = readLocalDate("Введите дату выезда (YYYY-MM-DD): ");
                    if (leavingDate != null) {
                        rentService.findByLeavingDate(leavingDate);
                    }
                    break;
                case 7:
                    Boolean payed = readBoolean("Введите статус оплаты (true/false): ");
                    if (payed != null) {
                        rentService.findByPayed(payed);
                    }
                    break;
                case 8:
                    Integer housingIdForRent = readInteger("Введите ID жилья: ");
                    Integer guestIdForRent = readInteger("Введите ID гостя: ");
                    BigDecimal priceInput = readBigDecimal("Введите цену аренды: ");
                    LocalDate rentDateInput = readLocalDate("Введите дату заезда (YYYY-MM-DD): ");
                    LocalDate leavingDateInput = readLocalDate("Введите дату выезда (YYYY-MM-DD): ");
                    Boolean isPaid = readBoolean("Введите статус оплаты (true/false): ");
                    if (housingIdForRent != null && guestIdForRent != null && priceInput != null && rentDateInput != null && leavingDateInput != null && isPaid != null) {
                        boolean created = rentService.create(housingIdForRent, guestIdForRent, priceInput, rentDateInput, leavingDateInput, isPaid);
                        System.out.println("Аренда создана: " + created);
                    }
                    break;
                case 9:
                    Integer id = readInteger("Введите ID аренды для удаления: ");
                    if (id != null) {
                        boolean deleted = rentService.deleteById(id);
                        System.out.println("Аренда удалена: " + deleted);
                    }
                    break;
                case 10:
                    Integer houseIdForRent = readInteger("Введите ID жилья: ");
                    String guestPassportSeries = readString("Введите серию паспорта гостя: ");
                    String guestPassportNumber = readString("Введите номер паспорта гостя: ");
                    LocalDate startDate = readLocalDate("Введите дату заезда (YYYY-MM-DD): ");
                    LocalDate endDate = readLocalDate("Введите дату выезда (YYYY-MM-DD): ");
                    if (houseIdForRent != null && guestPassportSeries != null && guestPassportNumber != null && startDate != null && endDate != null) {
                        boolean rented = rentService.rentHouse(houseIdForRent, guestPassportSeries, guestPassportNumber, startDate, endDate);
                        System.out.println("Жилье арендовано: " + rented);
                    }
                    break;
                case 11:
                    Integer rentalIdForPayment = readInteger("Введите ID аренды: ");
                    String payerPassportSeries = readString("Введите серию паспорта гостя: ");
                    String payerPassportNumber = readString("Введите номер паспорта гостя: ");
                    if (rentalIdForPayment != null && payerPassportSeries != null && payerPassportNumber != null) {
                        boolean paid = rentService.payRent(rentalIdForPayment, payerPassportSeries, payerPassportNumber);
                        System.out.println("Аренда оплачена: " + paid);
                    }
                    break;
                case 12:
                    BigDecimal total = rentService.totalSumOfRents();
                    System.out.println("Общая сумма всех аренд: " + total);
                    break;
                case 13:
                    Integer rentIdToFinish = readInteger("Введите ID аренды: ");
                    String finisherSeries = readString("Введите серию паспорта гостя: ");
                    String finisherNumber = readString("Введите номер паспорта гостя: ");
                    if (rentIdToFinish != null && finisherSeries != null && finisherNumber != null) {
                        boolean finished = rentService.finishRent(rentIdToFinish, finisherSeries, finisherNumber);
                        System.out.println("Аренда завершена: " + finished);
                    }
                    break;
                case 0:
                    back = true;
                    break;
            }
        }
    }

    // Helper methods for input
    private static Integer readInteger(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите целое число.");
            return null;
        }
    }

    private static Short readShort(String prompt) {
        System.out.print(prompt);
        try {
            return Short.parseShort(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите короткое целое число.");
            return null;
        }
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? null : input;
    }

    private static BigDecimal readBigDecimal(String prompt) {
        System.out.print(prompt);
        try {
            return new BigDecimal(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: введите десятичное число.");
            return null;
        }
    }

    private static Boolean readBoolean(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim().toLowerCase();
        if (input.equals("true") || input.equals("t") || input.equals("1") || input.equals("да")) {
            return true;
        } else if (input.equals("false") || input.equals("f") || input.equals("0") || input.equals("нет")) {
            return false;
        } else {
            System.out.println("Ошибка: введите true/false, да/нет, t/f или 1/0.");
            return null;
        }
    }

    private static LocalDate readLocalDate(String prompt) {
        System.out.print(prompt);
        try {
            return LocalDate.parse(scanner.nextLine().trim(), dateFormatter);
        } catch (DateTimeParseException e) {
            System.out.println("Ошибка: введите дату в формате YYYY-MM-DD.");
            return null;
        }
    }

    private static int readIntChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.printf("Пожалуйста, введите число от %d до %d: ", min, max);
                }
            } catch (NumberFormatException e) {
                System.out.print("Ошибка: введите число. Попробуйте снова: ");
            }
        }
    }

    private static void checkConnection() {
        EntityManagerFactory factory = HibernateUtils.getEntityManagerFactory();
        if (factory.isOpen()) {
            System.out.println("Подключение успешно");
        } else {
            System.out.println("Ошибка при подключении");
            throw new IllegalStateException("Ошибка подлючения к БД");
        }
    }
}