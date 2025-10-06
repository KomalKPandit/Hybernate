package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import com.entity.Student;

public class StudentDao {

    public void insertData() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        

        System.out.println("Data is inserted...");

        tr.commit();
        ss.close();
    }

    public void updateData() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        // HQL update
        String hqlQuery = "update Student set address=:address where id=:myid";
        MutationQuery query = ss.createMutationQuery(hqlQuery);
        query.setParameter("address", "Akola");
        query.setParameter("myid", 4);
        query.executeUpdate();

        System.out.println("Data is updated...");

        tr.commit();
        ss.close();
    }

    public void deleteData() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        String hqlQuery = "delete from Student where id=:myid";
        MutationQuery query = ss.createMutationQuery(hqlQuery);
        query.setParameter("myid", 1);
        query.executeUpdate();

        System.out.println("Data is deleted...");

        tr.commit();
        ss.close();
    }

    public void singleGetData() {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Student.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        // HQL select
        String hqlQuery = "from Student where id=:myid";
        Query<Student> query = ss.createQuery(hqlQuery, Student.class);
        query.setParameter("myid", 2);

        Student s = query.uniqueResult();
        System.out.println(s);

        tr.commit();
        ss.close();
    }
}
