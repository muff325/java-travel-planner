import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Travel Planner!");
        System.out.println();

        System.out.print("Enter the name of your trip: ");
        String name = input.nextLine();

        System.out.print("Enter your start date (YYYY-MM-DD): ");
        LocalDate startDate = LocalDate.parse(input.nextLine());

        System.out.print("Enter you end date (YYYY-MM-DD): ");
        LocalDate endDate = LocalDate.parse(input.nextLine());

        System.out.print("Enter your budget: ");
        double budget = Double.parseDouble(input.nextLine());

        Trip trip = new Trip(name, startDate, endDate, budget);

        System.out.print("How many destinations would you like to add? ");
        int numOfDestinations = Integer.parseInt(input.nextLine());

        for (int i = 0; i < numOfDestinations; i++) {
            System.out.print("Enter destination " + (i + 1) + ": ");
            String destination = input.nextLine();
            trip.addDestination(destination);
        }

        System.out.println();
        System.out.println("Trip created successfully!");
        System.out.println("Trip Name: " + trip.getName());
        System.out.println("Start Date: " + trip.getStartDate());
        System.out.println("End Date: " + trip.getEndDate());
        System.out.println("Budget: $" + trip.getBudget());

        System.out.println();
        System.out.println("Your Destinations:");
        for (String destination : trip.getDestinations()) {
            System.out.println("- " + destination);
        }

        input.close();

        
    }
}
