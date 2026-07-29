package Fundamental_task;

import java.util.Scanner;

public class Simple_Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter first number:");
        double num1 = input.nextDouble();
        System.out.println("Enter second number:");
        double num2 = input.nextDouble();
        System.out.println("choose the operation +,-,*,/");
        char op = input.next().charAt(0);
        switch (op) {
            case '+':
                System.out.println("Result=" + num1 + num2);
                break;
            case '-':
                System.out.println("Result="+ (num1 - num2));
                break;
            case '*':
                System.out.println("Result=" + num1 * num2);
                break;
            case '/':
                if (num2 == 0) {
                    System.out.println("cannot divide by zero");
                } else {
                    System.out.println("Result=" + (num1 / num2));
                }
                break;
            default:
                System.out.println("invalid operation");
        }
    }
}
