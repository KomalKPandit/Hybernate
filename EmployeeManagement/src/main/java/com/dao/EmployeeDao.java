package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;

import com.entity.Employee;
import com.mysql.cj.Query;

import jakarta.persistence.criteria.Root;

public class EmployeeDao {

    public void insertData() {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Employee.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session ss = sf.openSession();
        Transaction tr = ss.beginTransaction();

        Employee e = new Employee();
        e.setEmpname("Komal");
        e.setSalary(50000); 
        e.setEmail("panditkomal238@gmail.com");
        e.setAddress("Pune");
        
        System.out.println("Data is inserted...");

        tr.commit();
        ss.close();
    }

       
        public void updateData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Employee.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();

           

            int empid=1;
            Employee e = ss.get(Employee.class,empid);
            
            e.setAddress("aurangabad");

           
            ss.merge(e); 
            //ss.update(e);
    		ss.merge(e);


            System.out.println("Data is updated...");

            tr.commit();
            ss.close();
           
    }
        public void deleteData() {

            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml");
            cfg.addAnnotatedClass(Employee.class);

            SessionFactory sf = cfg.buildSessionFactory();
            Session ss = sf.openSession();
            Transaction tr = ss.beginTransaction();


            int empid=1;
            Employee e = ss.get(Employee.class,empid);
            
         
           
    		ss.remove(e);


            System.out.println("Data is deleted...");

            tr.commit();
            ss.close();
           
        
    
    
    
}
        public void SingleGetData() {
        	Configuration cfg = new Configuration();
    		cfg.configure("hibernate.cfg.xml");
    		cfg.addAnnotatedClass(Employee.class);

    		SessionFactory sf = cfg.buildSessionFactory();
    		Session ss = sf.openSession();
    		Transaction tr = ss.beginTransaction();

    		int empid = 2;
    		Employee e = ss.get(Employee.class,empid);
    		System.out.println(e);

    		tr.commit();
    		ss.close();
        }
        
        
        
        
//        public void GetAllRecord() {
//        	Configuration cfg = new Configuration();
//    		cfg.configure("hibernate.cfg.xml");
//    		cfg.addAnnotatedClass(Employee.class);
//
//    		SessionFactory sf = cfg.buildSessionFactory();
//    		Session ss = sf.openSession();
//    		Transaction tr = ss.beginTransaction();
//    		
//    		HibernateCriteriaBuilder hcb=ss.getCriteriaBuilder();
//    		JpaCriteriaBuilder <Employee> cq = hcb.createQuery(Employee.class);
//    		Root<Employee> s = cq.from(Employee.class);
//    		cq.select(e);
//    		
//    		
//    		Query<Employee>  query = ss.creareQuery(cq);
//    		List<Employee> list = query.list();
//    		
//    		for(Employee employee : list) {
//    			System.out.println(employee);
//    		}
//    		tr.commit();
//    		ss.close();
//        	
//        }
}
