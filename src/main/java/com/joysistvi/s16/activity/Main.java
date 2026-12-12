package com.joysistvi.s16.activity;

public class Main {
    public static void main(String[] args) {
        Ballpen ballpen = new Ballpen("Pilot", "Black", 20.0, 1.0);
        Marker marker = new Marker("Pentel", "Red", 35.0, true);
        Pencil pencil = new Pencil("Mongol", "Yellow", 10.0, "2B");

        System.out.println("=== testPen(): Ballpen ===");
        testPen(ballpen);
        System.out.println("\n=== testPen(): Marker ===");
        testPen(marker);
        System.out.println("\n=== testPen(): Pencil ===");
        testPen(pencil);

        System.out.println("\n=== testRefillable() ===");
        testRefillable(ballpen);
        System.out.println();
        testRefillable(marker);
        System.out.println();
        testRefillable(pencil);

        System.out.println("\n=== testClickable() ===");
        testClickable(ballpen);

        System.out.println("\n=== Overloaded write() methods ===");
        Pen writingDemo = new Ballpen("Pilot", "Black", 20.0, 1.0);
        writingDemo.write("Hello");
        writingDemo.write("Hello", "Blue");

        // Pen is abstract, so it cannot be instantiated directly:
        // Pen pen = new Pen("Generic", "Blue", 18.0);

        // Marker and Pencil do not implement Clickable, so these calls do not compile:
        // testClickable(marker);
        // testClickable(pencil);
    }

    public static void testPen(Pen pen) {
        System.out.println(pen);
        pen.write();
        pen.prepareToWrite();
        pen.store();
    }

    public static void testRefillable(Refillable refillable) {
        refillable.refill();
        System.out.println("Maximum refills: " + Refillable.MAX_REFILLS);
    }

    public static void testClickable(Clickable clickable) {
        clickable.click();
    }
}
