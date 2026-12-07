package actions.coach;

import actions.Actable;
import model.Club;
import model.Swimmer;
import service.AgeChecker;

import java.time.LocalDate;
import java.util.ArrayList;

public class CoachShowSeniorTeam implements Actable {

    @Override
    public void act(Club club) {
        AgeChecker ageChecker = new AgeChecker();
        ArrayList<Swimmer> seniorSwimmers = club.getSeniorSwimmers();

        IO.println("=== Senior Team ===");

        if (seniorSwimmers.isEmpty()) {
            IO.println("No swimmers found.");
            return;
        }

        for (Swimmer swimmer : seniorSwimmers) {
            int age = ageChecker.getAge(swimmer.getBirthDay(), LocalDate.now());
            IO.println(swimmer.getName() + " - Age: " + age);
        }
    }
}