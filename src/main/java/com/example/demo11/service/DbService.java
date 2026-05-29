package com.example.demo11.service;

import com.example.demo11.model.OrderView;
import com.example.demo11.util.HibernateConfiguration;

import java.util.List;

public class DbService {
    public List<OrderView> findAll(){
        try (var session = HibernateConfiguration.sessionFactory.openSession()){
            return session.createQuery("FROM OrderView", OrderView.class).list();
        }
    }
}
