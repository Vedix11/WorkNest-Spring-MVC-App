package com.worknest.dao;

import com.worknest.model.Task;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TaskDaoImpl implements TaskDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Task task) {
        sessionFactory.getCurrentSession().saveOrUpdate(task);
    }

    @Override
    public Task findById(int id) {
        return sessionFactory.getCurrentSession().get(Task.class, id);
    }

    @Override
    public List<Task> findAll() {
        Session session = sessionFactory.getCurrentSession();
        return session.createQuery("from Task", Task.class).list();
    }

    @Override
    public List<Task> findByUserId(int userId) {
        Session session = sessionFactory.getCurrentSession();
        Query<Task> query = session.createQuery("from Task where assignedTo.id = :userId", Task.class);
        query.setParameter("userId", userId);
        return query.list();
    }
}