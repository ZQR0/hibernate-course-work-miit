package com.yaroslav.course.util;

import com.yaroslav.course.entity.CampEntity;
import com.yaroslav.course.entity.GuestEntity;
import com.yaroslav.course.entity.HousingEntity;
import com.yaroslav.course.entity.InventoryEntity;
import com.yaroslav.course.entity.RentEntity;
import com.yaroslav.course.entity.ServiceEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class StartupDataFiller {

    private static final Logger logger = LoggerFactory.getLogger(StartupDataFiller.class);

    private StartupDataFiller() {
    }

    public static void seed() {
        EntityManager em = HibernateUtils.createEntityManager();
        EntityTransaction transaction = em.getTransaction();

        try {
            transaction.begin();

            Long campsCount = em.createQuery("SELECT COUNT(id) FROM CampEntity", Long.class)
                    .getSingleResult();
            if (campsCount > 0) {
                transaction.commit();
                logger.info("Без заполнения, данные уже есть");
                return;
            }

            CampEntity campPodsnezhnik = new CampEntity("Подснежник", "г.Сочи");
            CampEntity campSilentHill = new CampEntity("Silent Hill", "г.Саратов");
            CampEntity campZhemchuzhina = new CampEntity("Жемчужина Зауралья", "г.Курган");
            CampEntity campItCamp = new CampEntity("IT-Camp", "г.Казань");
            CampEntity campChebarkul = new CampEntity("Чебаркуль", "г.Чебаркуль");
            List.of(campPodsnezhnik, campSilentHill, campZhemchuzhina, campItCamp, campChebarkul)
                    .forEach(em::persist);
            em.flush();

            HousingEntity housing1 = new HousingEntity(campPodsnezhnik, (short) 5,
                    new BigDecimal("100.00"), "Тент",
                    "Убрано, немного разбито окно на втором этаже", false);
            HousingEntity housing2 = new HousingEntity(campSilentHill, (short) 4,
                    new BigDecimal("200.00"), "Коттедж", "Идеальное состояние", true);
            HousingEntity housing3 = new HousingEntity(campZhemchuzhina, (short) 1,
                    new BigDecimal("50.00"), "Барак",
                    "Самый убитый дом, который можно встретить", false);
            HousingEntity housing4 = new HousingEntity(campItCamp, (short) 5,
                    new BigDecimal("500.00"), "Особняк",
                    "Бассейн почищен, есть листва на земле", true);
            HousingEntity housing5 = new HousingEntity(campChebarkul, (short) 4,
                    new BigDecimal("75.00"), "Общежитие", "Жить можно", false);

            campPodsnezhnik.addHousing(housing1);
            campSilentHill.addHousing(housing2);
            campZhemchuzhina.addHousing(housing3);
            campItCamp.addHousing(housing4);
            campChebarkul.addHousing(housing5);

            housing1.addInventory(new InventoryEntity(housing1, (short) 4, (short) 4, (short) 2));
            housing2.addInventory(new InventoryEntity(housing2, (short) 2, (short) 20, (short) 15));
            housing3.addInventory(new InventoryEntity(housing3, (short) 1, (short) 1000, (short) 100));
            housing4.addInventory(new InventoryEntity(housing4, (short) 15, (short) 17, (short) 1900));
            housing5.addInventory(new InventoryEntity(housing5, (short) 10, (short) 2, (short) 2));

            housing4.addService(new ServiceEntity(housing4, new BigDecimal("400.99"), "Массаж"));
            housing2.addService(new ServiceEntity(housing2, new BigDecimal("99.99"), "Гриль-бар"));
            housing1.addService(new ServiceEntity(housing1, new BigDecimal("999.99"), "Бесплатные обеды"));
            housing5.addService(new ServiceEntity(housing5, new BigDecimal("99.99"), "Тараканы"));
            housing3.addService(new ServiceEntity(housing3, new BigDecimal("299.99"), "Уборка"));

            List.of(housing1, housing2, housing3, housing4, housing5).forEach(em::persist);
            em.flush();

            GuestEntity guest1 = new GuestEntity("Речкалов", "Ярослав", "Иванович",
                    "4619", "713342", new BigDecimal("46.99"));
            GuestEntity guest2 = new GuestEntity("Гарри", "Поттер", "Алексеевич",
                    "1111", "222222", new BigDecimal("4000.90"));
            GuestEntity guest3 = new GuestEntity("Пушкин", "Александр", "Сергеевич",
                    "4231", "124356", new BigDecimal("500000.99"));
            GuestEntity guest4 = new GuestEntity("Олегов", "Дарвидонт", "Николаевич",
                    "1290", "567823", new BigDecimal("30.99"));
            GuestEntity guest5 = new GuestEntity("Роналдо", "Криштиану", "Дмитриевич",
                    "5931", "629063", new BigDecimal("7743.99"));
            List.of(guest1, guest2, guest3, guest4, guest5).forEach(em::persist);
            em.flush();

            em.persist(new RentEntity(housing1, guest1, new BigDecimal("3999.99"),
                    LocalDate.of(2026, 4, 8), LocalDate.of(2026, 5, 8), true));
            em.persist(new RentEntity(housing2, guest2, new BigDecimal("999.99"),
                    LocalDate.of(2027, 3, 21), LocalDate.of(2027, 5, 28), false));
            em.persist(new RentEntity(housing3, guest3, new BigDecimal("499.99"),
                    LocalDate.of(2025, 4, 21), LocalDate.of(2025, 5, 21), true));
            em.persist(new RentEntity(housing4, guest4, new BigDecimal("99.99"),
                    LocalDate.of(2024, 3, 18), LocalDate.of(2029, 3, 18), false));
            em.persist(new RentEntity(housing5, guest5, new BigDecimal("499.44"),
                    LocalDate.of(2025, 12, 12), LocalDate.of(2025, 12, 15), true));

            transaction.commit();
            logger.info("Начальные данные добавлены");
        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

}
