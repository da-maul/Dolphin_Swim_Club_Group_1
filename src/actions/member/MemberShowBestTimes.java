package actions.member;

import actions.Actable;
import model.Club;
import model.Discipline;
import model.SwimResult;
import model.Swimmer;

import java.util.ArrayList;
import java.util.Comparator;

public class MemberShowBestTimes implements Actable {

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
        IO.println("\nPersonal bests for " + swimmer.getName() + ":");

        for (Discipline discipline : Discipline.values()) {

            ArrayList<SwimResult> results =
                    club.getSwimResultsByDiscipline(swimmerId, discipline);

            IO.println("\n" + discipline + ":");

            if (results.isEmpty()) {
                IO.println("No results found.");
                continue;
            }
            SwimResult bestTraining = results.stream()
                    .filter(result -> result.placement() == 0)
                    .min(Comparator.comparingDouble(SwimResult::time))
                    .orElse(null);

            SwimResult bestCompetition = results.stream()
                    .filter(result -> result.placement() > 0)
                    .min(Comparator.comparingDouble(SwimResult::time))
                    .orElse(null);
            if (bestTraining != null) {
                IO.println("Training best: " + bestTraining.time()
                        + " seconds | " + bestTraining.date());
            } else {
                IO.println("No training results.");
            }

            if (bestCompetition != null) {
                IO.println("Competition best: " + bestCompetition.time()
                        + " seconds | " + bestCompetition.date());
            } else {
                IO.println("No competition results.");
            }
        }
        }
}