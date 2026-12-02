package com.joysistvi.s04.activity;

public class Operator_Activity {
    public static void main(String[] args) {
        // Item 2: Logical AND (&&) - Event Entry Check
        int age = 20;
        boolean hasValidID = true;
        boolean canEnterEvent = (age >= 18) && hasValidID;

        // Item 3: Logical OR (||) - Class Suspension Check
        boolean isWeekend = false;
        boolean isHoliday = true;
        boolean hasNoClassesToday = isWeekend || isHoliday;

        // Item 4: Ternary Operator (? :) - Pass or Fail Evaluation
        int score = 82;
        String examResult = (score >= 75) ? "Passed" : "Failed";

        // Item 5: Ternary Operator (? :) - Larger Number Comparison
        int num = 45;
        int num2 = 78;
        int largerNumber = (num > num2) ? num : num2;

        // Item 6: Display the Output
        System.out.println("=========================================");
        System.out.println("    LOGICAL & TERNARY OPERATORS ACTIVITY ");
        System.out.println("=========================================");
        System.out.println("Allowed to enter event : " + canEnterEvent);
        System.out.println("No classes today       : " + hasNoClassesToday);
        System.out.println("Exam Result            : " + examResult);
        System.out.println("Larger Number          : " + largerNumber);
        System.out.println("=========================================");
    }
}