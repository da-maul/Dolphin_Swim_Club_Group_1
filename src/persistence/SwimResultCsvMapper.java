package persistence;

import model.*;

import java.time.LocalDate;

public class SwimResultCsvMapper {

    public static String toCsv(SwimResult result) {
        return result.date() + "," +
                result.discipline().name() + "," +
                result.event() + "," +
                result.swimmer().getSwimmerId() + "," +
                result.placement() + "," +
                result.time();
    }
    public static SwimResult fromCsv(String line, Club club) {
        String[] parts = line.split(",", -1);

        LocalDate date = LocalDate.parse(parts[0]);
        Discipline discipline = Discipline.valueOf(parts[1]);
        Event event = new Event(parts[2]);

        int swimmerId = Integer.parseInt(parts[3]);
        Swimmer swimmer = club.findSwimmerById(swimmerId);

        int placement = Integer.parseInt(parts[4]);
        double time = Double.parseDouble(parts[5]);

        return new SwimResult(date, discipline, event,
                swimmer, placement, time);
    }

}