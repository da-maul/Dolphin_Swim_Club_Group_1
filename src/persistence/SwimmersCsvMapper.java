package persistence;

import model.Discipline;
import model.Swimmer;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.StringJoiner;
public class SwimmersCsvMapper {
    private String disciplinesToCsv(Swimmer swimmer) {
        StringJoiner joiner = new StringJoiner(";");

        if (swimmer.getDisciplines() != null) {
            for (Discipline discipline : swimmer.getDisciplines()) {
                joiner.add(discipline.name());
            }
        }

        return joiner.toString();
    }
    private String coachToCsv(Swimmer swimmer) {
        if (swimmer.getCoach() == null) {
            return "";
        }

        return swimmer.getCoach().name();
    }
    public String toCsv(Swimmer swimmer) {
        return swimmer.getSwimmerId() + "," +
                swimmer.getName() + "," +
                swimmer.getBirthDay() + "," +
                swimmer.isCompetitive() + "," +
                swimmer.isActive() + "," +
                disciplinesToCsv(swimmer) + "," +
                swimmer.getUnpaidDues() + "," +
                coachToCsv(swimmer);
    }


    public Swimmer fromCsv(String line) {
        String[] parts = line.split(",", -1);

        int swimmerId = Integer.parseInt(parts[0]);
        String name = parts[1];
        LocalDate birthDay = LocalDate.parse(parts[2]);
        boolean isCompetitive = Boolean.parseBoolean(parts[3]);
        boolean isActive = Boolean.parseBoolean(parts[4]);
        double unpaidDues = Double.parseDouble(parts[6]);

        Swimmer swimmer = new Swimmer(swimmerId, name, birthDay);

        swimmer.setCompetitive(isCompetitive);
        swimmer.setActive(isActive);
        swimmer.setUnpaidDues(unpaidDues);

        swimmer.setDisciplines(new ArrayList<>());

        if (!parts[5].isEmpty()) {
            for (String discipline : parts[5].split(";")) {
                swimmer.getDisciplines().add(Discipline.valueOf(discipline));
            }
        }

        return swimmer;
    }


}
//Wario &