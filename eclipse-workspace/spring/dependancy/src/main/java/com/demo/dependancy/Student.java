package com.demo.dependancy;

public class Student {

    int id;
    String name;
    Address ad;
    Course c;

    // Default constructor
    public Student() {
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

    public Address getAd() {
        return ad;
    }

    public void setAd(Address ad) {
        this.ad = ad;
    }

    public Course getC() {
        return c;
    }

    public void setC(Course c) {
        this.c = c;
    }

    @Override
    public String toString() {
        return "Student [id=" + id
                + ", name=" + name
                + ", ad=" + ad
                + ", c=" + c + "]";
    }
}