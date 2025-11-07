package main.utils;

import main.model.Employee;
import java.io.*;
import java.util.List;

public class PayrollFileHandler {

    public static void savePayroll(List<Employee> employees) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("payroll.dat"))) {
            out.writeObject(employees);
            System.out.println("Payroll data saved successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Employee> loadPayroll() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("payroll.dat"))) {
            return (List<Employee>) in.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
