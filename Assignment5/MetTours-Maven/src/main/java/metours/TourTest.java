package metours;

import java.lang.reflect.Method;
import java.util.Scanner;

public class TourTest {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("1. Economy Tours");
            System.out.println("2. Premium Tours");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            System.out.print("Enter number of days: ");
            int days = sc.nextInt();

            System.out.print("Enter number of persons: ");
            int noPersons = sc.nextInt();

            System.out.println("\nTraveller Type");
            System.out.println("1. Normal");
            System.out.println("2. Senior Citizen");
            System.out.println("3. Woman");
            System.out.print("Enter traveller type: ");
            int travellerType = sc.nextInt();

            Tourism tour;
            if (choice == 1) {
                tour = new EconomyTours();
            } else if (choice == 2) {
                tour = new PremiumTours();
            } else {
                System.out.println("Invalid tour choice.");
                return;
            }

            String methodName;
            switch (travellerType) {
                case 1 -> methodName = "getTotalRent";
                case 2 -> methodName = "getTotalRentForSenior";
                case 3 -> methodName = "getTotalRentForWomen";
                default -> {
                    System.out.println("Invalid traveller type.");
                    return;
                }
            }

            Method method = tour.getClass().getMethod(methodName, int.class, int.class);
            Object result = method.invoke(tour, days, noPersons);

            System.out.println("\nClass Name: " + tour.getClass().getSimpleName());
            System.out.println("Method Name: " + method.getName());
            System.out.printf("Total Tour Expense: Rs. %.2f%n", result);
        } catch (ReflectiveOperationException e) {
            System.out.println("Could not call the selected method: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Input error: " + e.getMessage());
        }
    }
}
