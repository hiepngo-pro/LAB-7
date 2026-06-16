package com.lab7.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.lab7.entity.User;

public class UserDAO {
    private EntityManagerFactory factory = Persistence.createEntityManagerFactory("PolyOE");

    public User findById(String id) {
        EntityManager em = factory.createEntityManager();
        try {
            return em.find(User.class, id);
        } finally {
            em.close();
        }
    }

    public void close() {
        factory.close();
    }
}