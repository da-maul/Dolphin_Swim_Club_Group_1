package actions.member;

import actions.Actable;
import model.Club;
import model.Discipline;
import model.SwimResult;
import model.Swimmer;

import java.util.ArrayList;
import java.util.Comparator;

public class MemberShowSwimResults implements Actable {

    @Override
    public void act(Club club) {

        IO.print("Enter your member ID: ");

        int swimmerId;

        try {
            swimmerId = Integer.parseInt(IO.readln().trim());
        } catch (NumberFormatException e) {
            IO.println("Invalid member ID.");
            return;
        }

        Swimmer swimmer = club.findSwimmerById(swimmerId);

        if (swimmer == null) {
            IO.println("Member not found.");
            return;
        }

        if (!swimmer.isCompetitive()) {
            IO.println("You are not a competitive swimmer.");
            return;
        }
        Discipline[] disciplines = Discipline.values();

        IO.println("Select discipline:");

        for (int i = 0; i < disciplines.length; i++) {
            IO.println((i + 1) + ": " + disciplines[i]);
        }

        IO.print("Choose a discipline: ");

        int choice;

        try {
            choice = Integer.parseInt(IO.readln().trim());
        } catch (NumberFormatException e) {
            IO.println("Invalid input.");
            return;
        }

        if (choice < 1 || choice > disciplines.length) {
            IO.println("Invalid discipline.");
            return;
        }

        Discipline selectedDiscipline = disciplines[choice - 1];
        ArrayList<SwimResult> results =
                club.getSwimResultsByDiscipline(swimmerId, selectedDiscipline);

        if (results.isEmpty()) {
            IO.println("No results found for this discipline.");
            return;
        }
        IO.println("\nResults for " + selectedDiscipline + ":");

        for (SwimResult result : results) {
            IO.println(result.date() + " | " +
                    result.event() + " | " +
                    result.time() + " seconds");
        }
        SwimResult bestResult = results.stream()
                .min(Comparator.comparingDouble(SwimResult::time))
                .orElseThrow();

        IO.println("\nPersonal best: " + bestResult.time() + " seconds");
        IO.println("Date: " + bestResult.date());
    }
}