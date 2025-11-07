package main.model;

import java.io.Serializable;

public abstract class Employee implements Serializable {
    private int id;
    private String name;
    private double basicPay;

    public Employee(int id, String name, double basicPay) {
        this.id = id;
        this.name = name;
        this.basicPay = basicPay;
    }

    public abstract double calculateSalary();

    public void displayInfo() {
        System.out.println("ID: " + id + ", Name: " + name);
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getBasicPay() { return basicPay; }

    // Setters (optional)
    public void setName(String name) { this.name = name; }
    public void setBasicPay(double basicPay) { this.basicPay = basicPay; }
}
