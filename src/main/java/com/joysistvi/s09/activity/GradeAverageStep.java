package com.joysistvi.s09.activity;

import java.util.Scanner;

public class GradeAverageStep {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] subjects = {"Filipino", "English"};
        int[] grades = new int[subjects.length];

        System.out.print("Student name: ");
        String studentName = input.nextLine();

        for (int i = 0; i < subjects.length; i++) {
            System.out.print(subjects[i] + " grade: ");
            grades[i] = input.nextInt();
        }

        System.out.println("\nGrades Report");
        System.out.println("------------------------------------------------");
        System.out.printf("%-15s | %-12s | %-12s%n",
                "Student", subjects[0], subjects[1]);
        System.out.println("------------------------------------------------");
        System.out.printf("%-15s | %-12d | %-12d%n",
                studentName, grades[0], grades[1]);
        System.out.println("------------------------------------------------");

        input.close();
    }
}
