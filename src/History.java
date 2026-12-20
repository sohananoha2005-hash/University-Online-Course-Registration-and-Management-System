import java.io.*;
import java.util.ArrayList;

public class History {

    private ArrayList<String> records;

    private static final String HISTORY_FILE =
            "history_data.txt";

    public History() {
        records = new ArrayList<>();
    }

    public void addRecord(String record) {
        records.add(record);
        saveHistory();
    }
    public ArrayList<String> getRecords() {
        return records;
    }

    public void showHistory() {

        System.out.println("\nSYSTEM HISTORY ");

        if (records.isEmpty()) {
            System.out.println("No history available.");
            return;
        }

        for (String record : records) {
            System.out.println("- " + record);
        }
    }

    public void saveHistory() {

        try {

            FileWriter writer = new FileWriter(HISTORY_FILE);

            for (String record : records) {
                writer.write(record + "\n");
            }

            writer.close();

        } catch (IOException e) {

            System.out.println("Error saving history.");
        }
    }

    public void loadHistory() {

        File file = new File(HISTORY_FILE);

        if (!file.exists()) {
            return;
        }

        try {

            BufferedReader reader = new BufferedReader(new FileReader(file));

            String line;

            while ((line = reader.readLine()) != null) {

                if (!line.trim().isEmpty()) {
                    records.add(line);
                }
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error loading history.");
        }
    }
}