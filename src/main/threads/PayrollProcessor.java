package main.threads;

import main.model.Employee;
import main.utils.DataStore;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PayrollProcessor {
    public void processPayroll(DataStore<Employee> employees) {
        ExecutorService executor = Executors.newFixedThreadPool(2);
        for (Employee e : employees.getAll()) {
            executor.execute(() -> {
                double salary = e.calculateSalary();
                System.out.println("Payroll generated for " + e.getName() + ": " + salary);
            });
        }
        executor.shutdown();
    }
}
