package com.example;

import java.time.LocalDate;

public class Employee {
    private int id;
    private String name;
    private String motherName;
    private String city;
    private String address;
    private double salary;
    private double premium;
    private LocalDate entry;
    private LocalDate birth;
    private String birthPlace;
    
    public Employee() {
    }

    public Employee(String name, String motherName, String city, String address, double salary, double premium,
            LocalDate entry, LocalDate birth, String birthPlace) {
        this.name = name;
        this.motherName = motherName;
        this.city = city;
        this.address = address;
        this.salary = salary;
        this.premium = premium;
        this.entry = entry;
        this.birth = birth;
        this.birthPlace = birthPlace;
    }

    public Employee(int id, String name, String motherName, String city, String address, double salary, double premium,
            LocalDate entry, LocalDate birth, String birthPlace) {
        this.id = id;
        this.name = name;
        this.motherName = motherName;
        this.city = city;
        this.address = address;
        this.salary = salary;
        this.premium = premium;
        this.entry = entry;
        this.birth = birth;
        this.birthPlace = birthPlace;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public double getPremium() {
        return premium;
    }

    public void setPremium(double premium) {
        this.premium = premium;
    }

    public LocalDate getEntry() {
        return entry;
    }

    public void setEntry(LocalDate entry) {
        this.entry = entry;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public String getBirthPlace() {
        return birthPlace;
    }

    public void setBirthPlace(String birthPlace) {
        this.birthPlace = birthPlace;
    }

    
}
