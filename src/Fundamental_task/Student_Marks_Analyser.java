package Fundamental_task;

import java.util.Scanner;

public class Student_Marks_Analyser {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String[] names = new String[5];
        double[][] marks = new double[5][3];
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter student name:");
            names[i] = input.next();
            double sum = 0;
            for (int j = 0; j < 3; j++) {
                System.out.println("Enter mark of subject " + (j + 1));
                marks[i][j] = input.nextDouble();
                sum += marks[i][j];
            }
            double average = sum / 3;
            String grade;
            if (average >= 90)
                grade = "Excellent";
            else if (average >= 75)
                grade = "Good";
            else if (average >= 50)
                grade = "pass";
            else
                grade = "fail";
            System.out.println("Student :" + names[i]);
            System.out.println("Average :" + average);
            System.out.println("Grade:" + grade);
        }
        for (int j = 0; j < 3; j++) {
            double highest = marks[0][j];
            double lowest = marks[0][j];
            for (int i = 1; i < 5; i++) {
                if (marks[i][j] > highest)
                    highest = marks[i][j];
                if (marks[i][j] < lowest)
                    lowest = marks[i][j];
            }
            System.out.println("Subject "+(j+1));
            System.out.println("Highest="+highest);
            System.out.println("lowest"+lowest);
            System.out.println();
        }
    }

}


