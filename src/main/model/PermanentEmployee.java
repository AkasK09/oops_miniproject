package main.model;

public class PermanentEmployee extends Employee {
    private double bonus;

    public PermanentEmployee(int id, String name, double basicPay, double bonus) {
        super(id, name, basicPay);
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        // Use getter instead of accessing private field directly
        return getBasicPay() + bonus;
    }
}
