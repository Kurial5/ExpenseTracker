package ExpenseTracker.app;
import ExpenseTracker.model.Entry;
import ExpenseTracker.model.LogManager;

import javax.swing.*;
import java.time.*;
import java.util.List;
import java.util.Scanner;
import java.util.*;

public class ExpensesApp {
    static void main(String[] args) {
        JOptionPane.showMessageDialog(null,"Welcome, make sure to follow the instructions"
                ,"Expense Logger App",JOptionPane.PLAIN_MESSAGE);
        Scanner in = new Scanner(System.in);
        boolean running = true;
        LocalDate date = LocalDate.now();
        LogManager logManager = new LogManager();
        logManager.loadFromFile();
        List<Entry> entries = logManager.getEntries();
        while (running) {
            System.out.println("Welcome to the Expense Logger app made by Brayan Castellanos");
            System.out.println("Please select an option");
            System.out.println("Add: name,amount");
            System.out.println("View all");
            System.out.println("View totals");
            System.out.println("Exit");
            String command = in.nextLine();
            if (command.startsWith("Add:")) {
                String[] line = command.split(":", 2);
                if (line.length != 2 || line[1].trim().isEmpty()) {
                    System.out.println("Error: Name and amount were not entered correctly.\n");
                    JOptionPane.showMessageDialog(null,
                            "Error: Name and amount were not entered correctly.","Input Error",
                            JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                String[] entryArr = line[1].split(",");
                if (entryArr.length != 2) {
                    System.out.println("Error: Only 2 fields can be used for a new expense (name,amount).\n");
                    JOptionPane.showMessageDialog(null,"Error: Only 2 fields can be used for a " +
                            "new expense (name,amount)","Input Error",JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                try {
                    String name = entryArr[0].trim();
                    double amount = Double.parseDouble(entryArr[1].trim());

                    Entry entry = new Entry(name, amount, date);
                    logManager.addEntry(entry);
                    System.out.println("Successfully added entry!\n");
                    JOptionPane.showMessageDialog(null,"Successfully added entry.",
                            "Success",JOptionPane.PLAIN_MESSAGE);

                } catch (NumberFormatException e) {
                    System.out.println("Amount must be a valid number: " + e.getMessage() + "\n");
                    JOptionPane.showMessageDialog(null,"Amount must be a valid number: " +
                            e.getMessage(),"Input Error",JOptionPane.ERROR_MESSAGE);
                } catch (IllegalArgumentException e) {
                    System.out.println("Validation Error: " + e.getMessage() + "\n");
                    JOptionPane.showMessageDialog(null,"Validation Error: " + e.getMessage()
                            , "Validation Error",JOptionPane.ERROR_MESSAGE);
                }
                continue;
            }
            else if (command.startsWith("View all")) {
                if (entries.isEmpty()) {
                    System.out.println("No entries recorded yet.\n");
                    JOptionPane.showMessageDialog(null,"No entries recorded yet.","Input Error"
                            ,JOptionPane.PLAIN_MESSAGE);
                } else {
                    System.out.println();
                    for (int i = 0; i < entries.size(); i++) {
                        System.out.println((i + 1) + ". " + entries.get(i));
                    }
                    System.out.println();
                }
                continue;
            }
            if (command.startsWith("View totals")) {
                double total = 0;
                double dailyTotal = 0;
                for (Entry entry : entries) {
                    total += entry.getPrice();
                    if(entry.getDate().equals(LocalDate.now())){
                        dailyTotal += entry.getPrice();
                    }
                }
                System.out.println("\n"+"The overall total is: $" + total );
                System.out.println("The daily total is: $" + dailyTotal + "\n");
                continue;
            }
            if (command.startsWith("Exit")){
                running = false;
                logManager.saveToFile();
                System.out.println("Data saved. Exiting...");

            }
            else {
                System.out.println("Incorrectly formatted command. Please try again\n");
                JOptionPane.showMessageDialog(null,"Incorrectly formatted command. Please try again.", "Command Error",JOptionPane.ERROR_MESSAGE);


            }
        }
        in.close();

    }
}


