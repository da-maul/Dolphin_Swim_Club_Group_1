import java.time.LocalDate;
import java.util.ArrayList;

public class CoachShowJuniorTeam implements Actable {

    @Override
    public void act(Club club) {
        AgeChecker ageChecker = new AgeChecker();
        ArrayList<Swimmer> juniorSwimmers = club.getJuniorSwimmers();

        IO.println("=== Junior Team ===");

        if (juniorSwimmers.isEmpty()) {
            IO.println("No swimmers found.");
            return;
        }

        for (Swimmer swimmer : juniorSwimmers) {
            int age = ageChecker.getAge(swimmer.birthDay, LocalDate.now());
            IO.println(swimmer.name + " - Age: " + age);
        }
    }
}