package Fundamental_task;

import java.util.Scanner;

public class Mini_Banking_System {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
                double balance = 0.0;
                int choice;

                while (true) {
                    // Display menu
                    System.out.println("\n--- Mini Banking System ---");
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Exit");
                    System.out.print("Enter your choice (1-3): ");

                    // Check if input is a valid integer
                    if (scanner.hasNextInt()) {
                        choice = scanner.nextInt();
                    } else {
                        System.out.println("Invalid input. Please enter a number (1-3).");
                        scanner.next(); // Clear invalid input
                        continue;
                    }

                    switch (choice) {
                        case 1: // Deposit
                            System.out.print("Enter deposit amount: ");
                            double depositAmount = getPositiveAmount(scanner);
                            if (depositAmount > 0) {
                                balance += depositAmount;
                                System.out.println("Deposit successful. New balance: " + balance);
                            } else {
                                System.out.println("Deposit amount must be greater than 0.");
                            }
                            break;

                        case 2: // Withdraw
                            System.out.print("Enter withdrawal amount: ");
                            double withdrawAmount = getPositiveAmount(scanner);
                            if (withdrawAmount > 0 && withdrawAmount <= balance) {
                                balance -= withdrawAmount;
                                System.out.println("Withdrawal successful. New balance: " + balance);
                            } else if (withdrawAmount > balance) {
                                System.out.println("Insufficient balance. Cannot withdraw more.");
                            } else {
                                System.out.println("Withdrawal amount must be greater than 0.");
                            }
                            break;

                        case 3: // Exit
                            System.out.println("Thank you for using our system. Goodbye!");
                            scanner.close();
                            return;

                        default:
                            System.out.println("Invalid choice. Please enter a number between 1 and 3.");
                    }
                }
            }

            // Method to ensure positive number input
            public static double getPositiveAmount(Scanner scanner) {
                while (true) {
                    if (scanner.hasNextDouble()) {
                        double amount = scanner.nextDouble();
                        if (amount >= 0) {
                            return amount;
                        } else {
                            System.out.print("Amount cannot be negative. Please enter again: ");
                        }
                    } else {
                        System.out.print("Invalid input. Please enter a valid number: ");
                        scanner.next(); // Clear invalid input
                    }
                }
            }
        }
