import java.time.LocalDate;
import java.util.ArrayList;

public class Trip {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private double budget;
    private ArrayList<String> destinations;

    public Trip(String name, LocalDate startDate, LocalDate endDate, double budget) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.destinations = new ArrayList<>();
    }

    public void addDestination(String destination) {
        destinations.add(destination);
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

}