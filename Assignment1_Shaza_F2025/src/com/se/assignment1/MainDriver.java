package com.se.assignment1;

import java.util.Scanner;

public class MainDriver {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

        // Task a: Grade Calculator
        GradeCalculator gradeCalc = new GradeCalculator();

        double[] percentages = new double[5];
        double total = 0;

        // Get percentages for 5 courses
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter percentage for course " + (i + 1) + ": ");
            percentages[i] = sc.nextDouble();
            total += percentages[i];
        }

        // Print grades for each course
        System.out.println("\n--- Course Grades ---");
        for (int i = 0; i < 5; i++) {
            String grade = gradeCalc.calculateGrade(percentages[i]);
            System.out.println("Course " + (i + 1) + ": " + percentages[i] + "% -> Grade: " + grade);
        }

        // Calculate and print average
        double average = total / 5;
        String avgGrade = gradeCalc.calculateGrade(average);
        System.out.println("\nAverage Percentage: " + average + "%");
        System.out.println("Final Grade: " + avgGrade);
        
        // Task b: Miles to Km
        MilesToKmConverter milesConv = new MilesToKmConverter();
        System.out.print("Enter miles: ");
        double miles = sc.nextDouble();
        System.out.println(miles + " miles = " + milesConv.convertMilesToKm(miles) + " km");

        // Task c: Liters to Gallons
        LitersToGallonsConverter litersConv = new LitersToGallonsConverter();
        System.out.print("Enter liters: ");
        double liters = sc.nextDouble();
        System.out.println(liters + " liters = " + litersConv.convertLitersToGallons(liters) + " gallons");

        // Task d: Exchange Currency CAD to USD
        CurrencyConverter currencyConv = new CurrencyConverter();
        System.out.print("Enter amount in CAD: ");
        double cad = sc.nextDouble();
        System.out.println(cad + " CAD = " + currencyConv.convertCadToUsd(cad) + " USD");

        sc.close();

	}

}
