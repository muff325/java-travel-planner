public class Activity {
    private String name;
    private double estimatedCost;

    public Activity(String name, double estimatedCost) {
        this.name = name;
        this.estimatedCost = estimatedCost;
    }

    public String getName() {
        return name;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }
    
}
