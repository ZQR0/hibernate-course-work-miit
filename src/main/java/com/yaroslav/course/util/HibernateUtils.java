package com.yaroslav.course.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HibernateUtils {

    private static final Logger log = LoggerFactory.getLogger(HibernateUtils.class);
    private static volatile EntityManagerFactory emf;

    private HibernateUtils() {}

    public static EntityManagerFactory getEntityManagerFactory() {
        if (emf == null) {
            synchronized (HibernateUtils.class) {
                if (emf == null) {
                    emf = Persistence.createEntityManagerFactory("camp-pu");
                    log.info("Entity manager factory {} создан", emf.getName());
                }
            }
        }

        return emf;
    }

    public static EntityManager createEntityManager() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
            log.info("Entity manager {} закрыт", emf.getName());
        }
    }

}
