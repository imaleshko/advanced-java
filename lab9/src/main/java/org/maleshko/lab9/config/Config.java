package org.maleshko.lab9.config;

import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import org.maleshko.lab9.entity.Entry;
import org.maleshko.lab9.entity.Journal;

public class Config {
    private static SessionFactory sessionFactory;

    private Config() {
    }

    static void buildSessionFactory() {
        var configuration = new HibernatePersistenceConfiguration("DiaryUnit")
                .jdbcUrl("jdbc:mysql://localhost:3306/diary?createDatabaseIfNotExist=true")
                .jdbcCredentials("root", "password")
                .showSql(true, true, true);

        configuration.property("hibernate.hbm2ddl.auto", "update");
        configuration.managedClass(Entry.class);
        configuration.managedClass(Journal.class);

        sessionFactory = configuration.createEntityManagerFactory();
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    static void closeSessionFactory() {
        if (sessionFactory != null) {
            sessionFactory.close();
            sessionFactory = null;
        }
    }
}
