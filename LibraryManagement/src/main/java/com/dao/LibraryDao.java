package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Book;

public class LibraryDao {

    public void insertData() {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Book.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        Book b = new Book();
        b.setTitle("Ramayan");
        b.setAuthor("Valmiki"); 
        
        b.setTitle("Mahabhart");
        b.setAuthor("Vyas");
        
        ss.persist(b);
        
        System.out.println("Data is inserted...");

        tr.commit();
        ss.close();
    }

       
        public void updateData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Book.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();

           

            int bookid=1;
            Book b = ss.get(Book.class,bookid);
            
          b.setTitle("Mahabharat");
           
            ss.merge(b); 
            //ss.update(e);
    	

            System.out.println("Data is updated...");

            tr.commit();
            ss.close();
           
    }
        public void deleteData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Book.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();


            int bookid=1;
            Book b = ss.get(Book.class,bookid);
            
         
           
    		ss.remove(b);


            System.out.println("Data is deleted...");

            tr.commit();
            ss.close();
           
        
    
    
    
}
        public void SingleGetData() {
        	Configuration cfg = new Configuration();
    		cfg.configure("hibernate.cfg.xml");
    		cfg.addAnnotatedClass(Book.class);

    		SessionFactory sf = cfg.buildSessionFactory();
    		Session ss = sf.openSession();
    		Transaction tr = ss.beginTransaction();

    		int bookid = 1;
    		Book e = ss.get(Book.class,bookid);
    		System.out.println(e);

    		tr.commit();
    		ss.close();
        }
}
