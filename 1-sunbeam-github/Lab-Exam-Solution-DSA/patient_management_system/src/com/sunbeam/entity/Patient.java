package com.sunbeam.entity;

public class Patient {
    private int id;
    private String name;
    private String gender;
    private int age;
    private String disease;
    private double billAmount;

    public Patient(int id, String name, String gender, int age, String disease) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.disease = disease;
        this.billAmount = 0.0;
    }

    public int getId() {
        return id;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public void setBillAmount(double billAmount) {
        this.billAmount = billAmount;
    }

    @Override
    public String toString() {
        return "ID=" + id + ", Name=" + name + ", Gender=" + gender +
                ", Age=" + age + ", Disease=" + disease + ", Bill=" + billAmount;
    }
}
