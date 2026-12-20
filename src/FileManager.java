import java.io.*;

public class FileManager {

    private static final String FILE_NAME = "system_data.txt";

    public static void saveData(String data) {

        try {
            FileWriter writer = new FileWriter(FILE_NAME);

            writer.write(data);

            writer.close();

            System.out.println("Data saved successfully.");

        } catch (IOException e) {

            System.out.println("Error while saving data.");
        }
    }

    public static String loadData() {

        StringBuilder data = new StringBuilder();

        try {

            File file = new File(FILE_NAME);

            if (!file.exists()) {
                return "";
            }

            BufferedReader reader = new BufferedReader(new FileReader(file)
                    );

            String line;

            while ((line = reader.readLine()) != null) {

                data.append(line);
                data.append("\n");
            }

            reader.close();

        } catch (IOException e) {

            System.out.println("Error while loading data.");
        }

        return data.toString();
    }

 }