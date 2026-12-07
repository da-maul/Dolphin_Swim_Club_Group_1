package actions.coach;

import actions.Actable;
import model.Club;
import model.Discipline;
import model.SwimResult;

import java.util.ArrayList;
import java.util.Comparator;

public class CoachShowFiveBestTimesByDiscipline implements Actable {


    private ArrayList<SwimResult> createSublistByDiscipline(Club club, Discipline discipline){
        ArrayList<SwimResult> mainList = club.getSwimResults();
        ArrayList<SwimResult> subList = new ArrayList<>();
        for (SwimResult result : mainList){
            if (result.discipline() == discipline){
                subList.add(result);
            }
        }
        return subList;
    }

    private void printFiveBestTimes(ArrayList<SwimResult> subList){
        //sorts the list based on times
        subList.sort(Comparator.comparingDouble(SwimResult::time));
        //prints 5 best times
        for (int i = 0; i < 5; i++) {
            SwimResult result = subList.get(i);
            IO.println(result);
        }
    }

    @Override
    public void act(Club club) {
        ArrayList<SwimResult> butterflyList = createSublistByDiscipline(club, Discipline.BUTTERFLY);
        ArrayList<SwimResult> freestyleList = createSublistByDiscipline(club, Discipline.FREESTYLE);
        ArrayList<SwimResult> breaststrokeList = createSublistByDiscipline(club, Discipline.BREASTSTROKE);
        ArrayList<SwimResult> backstrokeList = createSublistByDiscipline(club, Discipline.BACKSTROKE);

        printFiveBestTimes(butterflyList);
        printFiveBestTimes(freestyleList);
        printFiveBestTimes(breaststrokeList);
        printFiveBestTimes(backstrokeList);
    }
}
