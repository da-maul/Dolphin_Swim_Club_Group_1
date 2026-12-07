package persistence;

import model.Club;
import model.SwimResult;

import java.io.*;
import java.util.ArrayList;

public class SwimResultCsvFileHandler {

    private final String filePath = "data/swimResults.csv";

    public void saveSwimResults(ArrayList<SwimResult> swimResults) {
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filePath))) {

            writer.write("date,discipline,event,swimmerId,placement,time");
            writer.newLine();

            for (SwimResult result : swimResults) {
                writer.write(SwimResultCsvMapper.toCsv(result));
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving swim results.");
        }
    }

    public ArrayList<SwimResult> loadSwimResults(Club club) {
        ArrayList<SwimResult> swimResults = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filePath))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {
                swimResults.add(
                        SwimResultCsvMapper.fromCsv(line, club));
            }

        } catch (IOException e) {
            System.out.println("Error loading swim results.");
        }

        return swimResults;
    }
}