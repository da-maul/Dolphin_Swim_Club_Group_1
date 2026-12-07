package actions.owner;

import actions.Actable;
import model.Club;
import model.Swimmer;
import persistence.SwimmerCsvFileHandler;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class SwimmerRegistration implements Actable {

    private final Club club;
    private final SwimmerCsvFileHandler fileHandler;


    public SwimmerRegistration(Club club, SwimmerCsvFileHandler fileHandler) {
        this.club = club;
        this.fileHandler = fileHandler;
    }
    @Override
    public void act(Club club) {
        addSwimmer();
    }

    private String readName() {
        while (true) {
            IO.print("Enter name: ");
            String name = IO.readln().trim();

            if (!name.isEmpty()) {
                return name;
            }

            IO.println("Name cannot be empty.");
        }
    }

    private LocalDate readBirthDay() {
        while (true) {
            IO.print("Enter birth date (yyyy-mm-dd): ");
            String input = IO.readln().trim();

            try {
                LocalDate date = LocalDate.parse(input);

                if (date.isAfter(LocalDate.now())) {
                    IO.println("Birth date cannot be in the future.");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                IO.println("Invalid date. Use yyyy-mm-dd.");
            }
        }
    }

    private boolean readBoolean(String message) {
        while (true) {
            IO.print(message);
            String input = IO.readln().trim();

            if (input.equalsIgnoreCase("yes")) {
                return true;
            }

            if (input.equalsIgnoreCase("no")) {
                return false;
            }

            IO.println("Invalid input. Enter yes or no.");
        }
    }

    public void addSwimmer() {
        String name = readName();
        LocalDate birthDay = readBirthDay();

        boolean active = readBoolean("Active (yes/no): ");
        boolean competitive =
                active && readBoolean("Competitive (yes/no): ");

        int swimmerId = generateSwimmerId();

        Swimmer swimmer = new Swimmer(swimmerId, name, birthDay);

        swimmer.setActive(active);
        swimmer.setCompetitive(competitive);

        club.registerSwimmer(swimmer);
        fileHandler.saveSwimmers(club.getSwimmers());

        IO.println("Swimmer registered: " + swimmer);
    }

    private int generateSwimmerId() {
        int maxId = 1000;

        for (Swimmer swimmer : club.getSwimmers()) {
            if (swimmer.getSwimmerId() > maxId) {
                maxId = swimmer.getSwimmerId();
            }
        }

        return maxId + 1;
    }
}
//Wario &
