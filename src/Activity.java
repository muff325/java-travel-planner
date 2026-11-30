import java.time.LocalDate;
import java.time.LocalTime;

public class Activity {
    private String name;
    private double estimatedCost;
    private LocalDate scheduledDate;
    private LocalTime scheduledTime;

    public Activity(String name, double estimatedCost,
                    LocalDate scheduledDate, LocalTime scheduledTime) {
        this.name = name;
        this.estimatedCost = estimatedCost;
        this.scheduledDate = scheduledDate;
        this.scheduledTime = scheduledTime;
    }

    public String getName() {
        return name;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public LocalDate getScheduledDate() {
        return scheduledDate;
    }

    public LocalTime getScheduledTime() {
        return scheduledTime;
    }
}
