/**
 * CSC-320 Module 3 Critical Thinking Assignment
 * Option #2 – Grocery Bill Calculator
 *
 * Calculates original and discounted grocery expenses for a 4-week month.
 * Author: Amy Branson
 * Date: 2025-06-29
 */

import java.util.Scanner;

public class Main {

    private static final int NUM_WEEKS = 4;
    private static final double DEFAULT_COUPON = 0.10;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {

            // 1. Coupon input & validation
            System.out.print("Enter coupon amount as decimal (e.g., 0.10): ");
            double coupon = sc.nextDouble();

            // compound relational operator for validation
            if (coupon <= 0 || coupon > 1) {
                System.out.printf("Invalid coupon (%.2f). Defaulting to %.0f%%%n",
                        coupon, DEFAULT_COUPON * 100);
                coupon = DEFAULT_COUPON;
            }

            // 2. Weekly inputs
            double monthlyTotal = 0;
            for (int week = 1; week <= NUM_WEEKS; week++) {
                System.out.printf("Week %d bill: $", week);
                double bill = sc.nextDouble();
                monthlyTotal += bill;
            }

            // 3. Calculations
            double weeklyAvg = monthlyTotal / NUM_WEEKS;
            double discountedMonthlyTotal = monthlyTotal * (1 - coupon);
            double discountedWeeklyAvg = discountedMonthlyTotal / NUM_WEEKS;

            // 4. Output
            System.out.println("\n----- Grocery Summary -----");
            System.out.printf("Monthly total (no coupon):   $%.2f%n", monthlyTotal);
            System.out.printf("Weekly average (no coupon):  $%.2f%n", weeklyAvg);
            System.out.printf("Monthly total (with coupon): $%.2f%n", discountedMonthlyTotal);
            System.out.printf("Weekly average (with coupon):$%.2f%n", discountedWeeklyAvg);
        }
    }
}
