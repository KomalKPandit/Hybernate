package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.entity.Hotel;

public class HotelDao {

    public void insertData() {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Hotel.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        Hotel h = new Hotel();
        h.setHotelname("five star");
        h.setLocation("cidco");
       
        ss.persist(h);
        
        System.out.println("Data is inserted...");

        tr.commit();
        ss.close();
    }

       
        public void updateData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Hotel.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();
           int hotelid=1;
           Hotel h = ss.get(Hotel.class,hotelid);
           
          h.setHotelname("rama");
          
           
            ss.merge(h); 
            //ss.update(h);
    	

            System.out.println("Data is updated...");

            tr.commit();
            ss.close();
           
    }
        public void deleteData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Hotel.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();


            int hotelid=1;
            Hotel h = ss.get(Hotel.class,hotelid);
            
         
           
    		ss.remove(h);


            System.out.println("Data is deleted...");

            tr.commit();
            ss.close();
           
        
    
    
    
}
        public void SingleGetData() {
        	Configuration cfg = new Configuration();
    		cfg.configure("hibernate.cfg.xml");
    		cfg.addAnnotatedClass(Hotel.class);

    		SessionFactory sf = cfg.buildSessionFactory();
    		Session ss = sf.openSession();
    		Transaction tr = ss.beginTransaction();

    		int hotelid = 1;
    		Hotel h = ss.get(Hotel.class,hotelid);
    		System.out.println(h);

    		tr.commit();
    		ss.close();
        }
}
