package main.app;

import main.model.*;
import main.utils.*;
import main.threads.*;
import main.db.*;

public class MainApp {
    public static void main(String[] args) {
        try {
            DataStore<Employee> store = new DataStore<>();
            store.add(new PermanentEmployee(1, "Akash", 30000, 5000));
            store.add(new ContractEmployee(2, "Ravi", 600, 35));

            PayrollProcessor processor = new PayrollProcessor();
            processor.processPayroll(store);

            PayrollFileHandler.savePayroll(store.getAll());

            for (Employee e : store.getAll()) {
                double salary = e.calculateSalary();
                DatabaseConnector.insertEmployee(e, salary);
            }

            System.out.println("✅ All operations completed successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
