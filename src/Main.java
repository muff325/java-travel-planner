import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Trip trip = null;

        System.out.println("Welcome to the Travel Planner!");
        System.out.println();
        System.out.println("1. Create a new trip");
        System.out.println("2. Load a saved trip");
        System.out.print("Choose an option: ");

        int choice = Integer.parseInt(input.nextLine());

        if (choice == 1) {

            System.out.print("Enter the name of your trip: ");
            String name = input.nextLine();

            System.out.print("Enter your start date (YYYY-MM-DD): ");
            LocalDate startDate = LocalDate.parse(input.nextLine());

            System.out.print("Enter your end date (YYYY-MM-DD): ");
            LocalDate endDate = LocalDate.parse(input.nextLine());

            System.out.print("Enter your budget: ");
            double budget = Double.parseDouble(input.nextLine());

            trip = new Trip(name, startDate, endDate, budget);

            System.out.print("How many destinations would you like to add? ");
            int numOfDestinations = Integer.parseInt(input.nextLine());

            for (int i = 0; i < numOfDestinations; i++) {
                System.out.print("Enter destination " + (i + 1) + ": ");
                String destination = input.nextLine();
                trip.addDestination(destination);
            }

            System.out.print("How many activities do you want to add? ");
            int numberOfActivities = Integer.parseInt(input.nextLine());

            for (int i = 0; i < numberOfActivities; i++) {
                System.out.print("Enter activity " + (i + 1) + ": ");
                String activityName = input.nextLine();

                System.out.print("Enter estimated cost: $");
                double estimatedCost = Double.parseDouble(input.nextLine());

                System.out.print("Enter activity date (YYYY-MM-DD): ");
                LocalDate activityDate = LocalDate.parse(input.nextLine());

                System.out.print("Enter activity time (HH:MM): ");
                LocalTime activityTime = LocalTime.parse(input.nextLine());

                Activity activity = new Activity(
                    activityName, estimatedCost, activityDate, activityTime);

                trip.AddActivity(activity);
            }

        } else if (choice == 2) {

            try {
                trip = FileManager.loadTrip("trip.txt");
                System.out.println();
                System.out.println("Trip loaded successfully!");

            } catch (IOException e) {
                System.out.println("Could not load the saved trip.");
                input.close();
                return;
            }

        } else {
            System.out.println("Invalid option.");
            input.close();
            return;
        }

        System.out.println();
        System.out.println("Trip Details:");
        System.out.println("Trip Name: " + trip.getName());
        System.out.println("Start Date: " + trip.getStartDate());
        System.out.println("End Date: " + trip.getEndDate());
        System.out.println("Budget: $" + trip.getBudget());

        System.out.println();
        System.out.println("Your Destinations:");
        for (String destination : trip.getDestinations()) {
            System.out.println("- " + destination);
        }

        System.out.println();
        System.out.println("Your Activities:");

        for (Activity activity : trip.getActivities()) {
            System.out.println(activity.getName()
                + " | " + activity.getScheduledDate()
                + " at " + activity.getScheduledTime()
                + " | $" + activity.getEstimatedCost());
        }

        System.out.println();
        System.out.println("Expense Summary:");

        double totalExpenses = trip.calculateTotalExpenses();
        double remainingBudget = trip.calculateRemainingBudget();

        System.out.printf("Total Expenses: $%.2f%n", totalExpenses);
        System.out.printf("Original Budget: $%.2f%n", trip.getBudget());
        System.out.printf("Remaining Budget: $%.2f%n", remainingBudget);

        if (remainingBudget < 0) {
            System.out.println("Warning: You are over your budget!");
        } else {
            System.out.println("You are within your budget!");
        }

        System.out.println();
        System.out.print("Would you like to save this trip? (yes/no): ");
        String saveChoice = input.nextLine();

        if (saveChoice.equalsIgnoreCase("yes")) {
            try {
                FileManager.saveTrip(trip, "trip.txt");
                System.out.println("Trip saved successfully!");
            } catch (IOException e) {
                System.out.println("Could not save the trip.");
            }
        }

        input.close();
    }
}
