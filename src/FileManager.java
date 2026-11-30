import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.time.LocalDate;

public class FileManager {
    public static void saveTrip(Trip trip, String filename) throws IOException {
        BufferedWriter writer = new BufferedWriter(
            new FileWriter(filename));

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
                writer.write("ACTIVITY:" + activity.getName() + "|" + activity.getEstimatedCost());
                writer.newLine(); 
            }
            writer.close();
    }

    public static Trip loadTrip(String filename) throws IOException {
        BufferedReader reader = new BufferedReader(
            new FileReader(filename)
        );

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

                String activityInfo = line.substring(9);
                int seperator = activityInfo.lastIndexOf("|");

                String activityName = activityInfo.substring(0, seperator);
                double cost = Double.parseDouble(
                    activityInfo.substring(seperator + 1)
                );

                activities.add(new Activity(activityName, cost));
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
