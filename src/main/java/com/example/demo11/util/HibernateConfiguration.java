package com.example.demo11.util;

import com.example.demo11.model.OrderView;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateConfiguration {
    public static SessionFactory sessionFactory;
    private static Configuration conf;

    static {
        conf = new Configuration()
                .setProperty("hibernate.connection.url", "jdbc:postgresql://localhost:5432/postgres")
                .setProperty("hibernate.connection.username", "postgres")
                .setProperty("hibernate.connection.password", "root")
                .addAnnotatedClass(OrderView.class);

        sessionFactory = conf.buildSessionFactory();
    }
}
