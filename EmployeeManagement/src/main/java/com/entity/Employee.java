package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empid;
    
    private String empname;
    private double salary;   // Changed to double
    private String email;    // Changed to String
    private String address;

    // Getters and Setters
    public int getEmpid() {
        return empid;
    }
    public void setEmpid(int empid) {
        this.empid = empid;
    }
    
    public String getEmpname() {
        return empname;
    }
    public void setEmpname(String empname) {
        this.empname = empname;
    }
    
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

    // Constructor
    public Employee(int empid, String empname, double salary, String email, String address) {
        super();
        this.empid = empid;
        this.empname = empname;
        this.salary = salary;
        this.email = email;
        this.address = address;
    }

    public Employee() {
        super();
    }

    // toString
    @Override
    public String toString() {
        return "Employee [empid=" + empid + ", empname=" + empname + ", salary=" + salary
                + ", email=" + email + ", address=" + address + "]";
    }
}
