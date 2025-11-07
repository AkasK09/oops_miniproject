package main.ui;

import main.model.*;
import main.db.*;
import javax.swing.*;
import java.awt.*;

public class PayrollGUI extends JFrame {
    private JTextField nameField;
    private JTextField basicPayField;
    private JTextField bonusField;
    private JButton generateBtn, saveBtn, exitBtn;
    private JTextArea outputArea;
    private Employee currentEmployee = null;

    public PayrollGUI() {
        setTitle("Employee Payroll Management");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ====== Header ======
        JLabel header = new JLabel("EMPLOYEE PAYROLL SYSTEM", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(header, BorderLayout.NORTH);

        // ====== Input Panel ======
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        inputPanel.add(new JLabel("Employee Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Basic Pay:"));
        basicPayField = new JTextField();
        inputPanel.add(basicPayField);
        inputPanel.add(new JLabel("Bonus / Allowance:"));
        bonusField = new JTextField();
        inputPanel.add(bonusField);
        add(inputPanel, BorderLayout.CENTER);

        // ====== Output area ======
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setBorder(BorderFactory.createTitledBorder("Payroll Details"));
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        // ====== Button Panel ======
        JPanel buttonPanel = new JPanel(new FlowLayout());
        generateBtn = new JButton("Generate Payroll");
        saveBtn = new JButton("Save to DB");
        exitBtn = new JButton("Exit");
        buttonPanel.add(generateBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(exitBtn);
        add(buttonPanel, BorderLayout.PAGE_END);

        // ====== Event: Generate Payroll ======
        generateBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double basicPay = Double.parseDouble(basicPayField.getText().trim());
                double bonus = Double.parseDouble(bonusField.getText().trim());

                currentEmployee = new PermanentEmployee(0, name, basicPay, bonus);

                double salary = currentEmployee.calculateSalary();

                outputArea.setText("Payroll generated successfully!\n\n");
                outputArea.append("Employee Name: " + name + "\n");
                outputArea.append("Basic Pay: ₹" + basicPay + "\n");
                outputArea.append("Bonus: ₹" + bonus + "\n");
                outputArea.append("Total Salary: ₹" + salary + "\n");

                JOptionPane.showMessageDialog(null, "Payroll generated for " + name + "!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Invalid input. Please check the values.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ====== Event: Save to DB ======
        saveBtn.addActionListener(e -> {
            try {
                if (currentEmployee == null) {
                    JOptionPane.showMessageDialog(null, "Please generate payroll first.");
                    return;
                }
                double salary = currentEmployee.calculateSalary();
                DatabaseConnector.insertEmployee(currentEmployee, salary);
                JOptionPane.showMessageDialog(null, "Payroll saved successfully to database!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // ====== Event: Exit ======
        exitBtn.addActionListener(e -> System.exit(0));

        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PayrollGUI().setVisible(true));
    }
}
