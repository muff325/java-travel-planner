
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.LocalTime;

public class FileManager {

    public static void saveTrip(Trip trip, String filename) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));

        writer.write("NAME:" + trip.getName());
        writer.newLine();

        writer.write("START:" + trip.getStartDate());
        writer.newLine();

        writer.write("END:" + trip.getEndDate());
        writer.newLine();

        writer.write("BUDGET:" + trip.getBudget());
        writer.newLine();

        for (String destination : trip.getDestinations()) {
            writer.write("DESTINATION:" + destination);
            writer.newLine();
        }

        for (Activity activity : trip.getActivities()) {
            writer.write("ACTIVITY:" + activity.getName() + "|"
                    + activity.getEstimatedCost() + "|"
                    + activity.getScheduledDate() + "|"
                    + activity.getScheduledTime());
            writer.newLine();
        }

        writer.close();
    }

    public static Trip loadTrip(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(filename));

        String name = "";
        LocalDate startDate = null;
        LocalDate endDate = null;
        double budget = 0;

        ArrayList<String> destinations = new ArrayList<>();
        ArrayList<Activity> activities = new ArrayList<>();

        String line;

        while ((line = reader.readLine()) != null) {
            if (line.startsWith("NAME:")) {
                name = line.substring(5);
            } else if (line.startsWith("START:")) {
                startDate = LocalDate.parse(line.substring(6));
            } else if (line.startsWith("END:")) {
                endDate = LocalDate.parse(line.substring(4));
            } else if (line.startsWith("BUDGET:")) {
                budget = Double.parseDouble(line.substring(7));
            } else if (line.startsWith("DESTINATION:")) {
                destinations.add(line.substring(12));
            } else if (line.startsWith("ACTIVITY:")) {
                String[] parts = line.substring(9).split("\\|");

                String activityName = parts[0];
                double cost = Double.parseDouble(parts[1]);
                LocalDate date = LocalDate.parse(parts[2]);
                LocalTime time = LocalTime.parse(parts[3]);

                Activity activity = new Activity(activityName, cost, date, time);
                activities.add(activity);
            }
        }

        reader.close();

        Trip trip = new Trip(name, startDate, endDate, budget);

        for (String destination : destinations) {
            trip.addDestination(destination);
        }

        for (Activity activity : activities) {
            trip.AddActivity(activity);
        }

        return trip;
    }
}
