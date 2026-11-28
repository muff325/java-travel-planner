import java.time.LocalDate;
import java.util.ArrayList;

public class Trip {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private double budget;
    private ArrayList<String> destinations;
    private ArrayList<Activity> activities;

    public Trip(String name, LocalDate startDate, LocalDate endDate, double budget) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.destinations = new ArrayList<>();
        this.activities = new ArrayList<>();
    }

    public void addDestination(String destination) {
        destinations.add(destination);
    }

    public void AddActivity(Activity activity) {
        activities.add(activity);
    }

    public String getName() {
        return name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public double getBudget() {
        return budget;
    }

    public ArrayList<String> getDestinations() {
        return destinations;
    }

    public ArrayList<Activity> getActivities() {
        return activities;
    }

    public double calculateTotalExpenses() {
        double total = 0;

        for (Activity activity : activities) {
            total += activity.getEstimatedCost();
        }

        return total;
    }

    public double calculateRemainingBudget() {
        return budget - calculateTotalExpenses();
    }

}