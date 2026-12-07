package actions.coach;

import actions.Actable;
import model.*;
import persistence.SwimResultCsvFileHandler;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class CoachAddTimeToSwimmer implements Actable {
    private final SwimResultCsvFileHandler fileHandler =
            new SwimResultCsvFileHandler();

    private void addSwimmerTime(Club club){
        ArrayList<SwimResult> swimResults = club.getSwimResults();
        ArrayList<Event> events = getEventsFromResultsList(swimResults);

        Swimmer swimmerToAdd;
        Discipline disciplineToAdd;
        int placementToAdd;
        double timeToAdd;

        //this method could probably be stronger, but because dates/events are tied so tightly together
        //this method is going to make an assumption that the USER is only going to be inputting events
        //one event at a time, and thus, will only prompt to keep change Swimmers rather than Events

        //prompts user which event to add a time to (either new/old event)
        //probably should be its own method but IDC
        boolean isCompetitive = readBoolean("Is this a competitive event? (yes/no)");
        boolean newEvent = readBoolean("Adding times to new event? (yes/no)");
        Event eventToAdd;
        LocalDate dateToAdd;

        if (!isCompetitive){
            eventToAdd = new Event("training");
            dateToAdd = readDate();
        }
        else if (newEvent){
            while (true) {
                IO.print("Enter new event name: ");
                String name = IO.readln().trim();

                if (!name.isEmpty()) {
                    eventToAdd = new Event(name);
                    dateToAdd = readDate();
                    break;
                }
                else {IO.println("model.Event name cannot be empty.");}

            }
        }
        else {
            eventToAdd = searchEventByName(events);
            dateToAdd = inferDateByEvent(swimResults, eventToAdd);
            if (eventToAdd == null) {
                return;
            }
        }

        boolean userNotDoneWithEvent = true;
        boolean userNotDoneWithSwimmer = true;

        //these while loops allow the USER to continue inputting times on the same EVENT and SWIMMER
        while (userNotDoneWithEvent) {
            userNotDoneWithSwimmer = true;

            swimmerToAdd = club.findSwimmerById(promptID());

            if (swimmerToAdd == null) {
                IO.println("Swimmer not found.");
                continue;
            }
            while (userNotDoneWithSwimmer) {
                disciplineToAdd = promptDiscipline();
                timeToAdd = promptTime();
                placementToAdd = promptPlacement();

                //finally adding the fucking time
                SwimResult resultToAdd = new SwimResult(dateToAdd, disciplineToAdd, eventToAdd, swimmerToAdd, placementToAdd, timeToAdd);
                club.getSwimResults().add(resultToAdd);
                fileHandler.saveSwimResults(club.getSwimResults());
                IO.println("Swim result successfully recorded.");

                userNotDoneWithSwimmer = readBoolean("Keep inputting times for this swimmer? (yes/no):");
            }
            userNotDoneWithEvent = readBoolean("Keep inputting times for this event? (yes/no):");
        }
            }

    private double promptTime() {
        while (true) {
            IO.print("Enter swim time in seconds: ");
            String input = IO.readln().trim();

            try {
                double time = Double.parseDouble(input);

                if (!Double.isFinite(time) || time <= 0) {
                    IO.println("Time must be a positive number.");
                    continue;
                }

                return time;

            } catch (NumberFormatException e) {
                IO.println("Please enter a decimal number (in seconds).");
            }
        }
    }

    private int promptID(){
        while (true) {
            IO.print("Enter Swimmer's ID: ");
            String input = IO.readln().trim();
            try{
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Please enter a whole number.");
            }
        }
    }

    private Discipline promptDiscipline(){
        while (true) {
            IO.print("Which discipline? : ");
            String input = IO.readln().trim().toLowerCase();

            if (!input.isEmpty()) {
                switch (input){
                    case "butterfly", "bf" : return Discipline.BUTTERFLY;
                    case "freestyle", "fs" : return Discipline.FREESTYLE;
                    case "breaststroke", "br" : return Discipline.BREASTSTROKE;
                    case "backstroke", "ba" : return Discipline.BACKSTROKE;
                }
            }
            IO.println("incorrect/missing discipline");
            IO.println("Valid Disciplines: butterfly(bf), freestyle(fs), breaststroke(br), backstroke(ba)");
        }
    }

    private int promptPlacement(){
        while (true) {
            IO.print("Enter placement (if training input 0 :");
            String input = IO.readln().trim();
            try{
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                IO.println("Please enter a whole number.");
            }
        }
    }

    private LocalDate inferDateByEvent(ArrayList<SwimResult> swimResults, Event event){
        //very stupid method for getting the date from the list of swim results
        //dates honestly should have been on the EVENT (but I guess then training dates wouldn't have made sense)
        for (SwimResult result : swimResults){
            if (result.event().equals(event)){
                return result.date();
            }
        }
        return null;
    }

    private Event searchEventByName(ArrayList<Event> events){
        String eventName = "";
        boolean hasNotYetInputtedValidName = true;
        boolean userChoseToRetry = true;

        while(userChoseToRetry) {
            //first part is to input name and check if it is valid
            while (hasNotYetInputtedValidName) {
                IO.print("Enter event name to search: ");
                String name = IO.readln().trim();

                if (!name.isEmpty()) {
                    eventName = name;
                    hasNotYetInputtedValidName = false;
                }
                IO.println("model.Event name cannot be empty.");
            }
            hasNotYetInputtedValidName = true; //cleanup for second loops in case event is not found

            //second part searches the event list by name provided, prompts user if they want to search again or not.
            for (Event event : events) {
                if (event.name().equalsIgnoreCase(eventName)) {
                    return event;
                } else {
                    IO.println("no event by that name");
                    userChoseToRetry = readBoolean("Would you like to search again? (yes/no):");
                }
            }
        }
        return null;
    }

    private ArrayList<Event> getEventsFromResultsList(ArrayList<SwimResult> swimResults){
        ArrayList<Event> eventReturn = new ArrayList<>();
        for (SwimResult result : swimResults){
            if (!eventReturn.contains(result.event())){
                eventReturn.add(result.event());
            }
        }
        return eventReturn;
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

    private LocalDate readDate() {
        while (true) {
            IO.print("Enter date of event (yyyy-mm-dd): ");
            String input = IO.readln().trim();

            try {
                LocalDate date = LocalDate.parse(input);

                if (date.isAfter(LocalDate.now())) {
                    IO.println("date cannot be in the future.");
                    continue;
                }

                return date;

            } catch (DateTimeParseException e) {
                IO.println("Invalid date. Use yyyy-mm-dd.");
            }
        }
    }

    @Override
    public void act(Club club) {
        addSwimmerTime(club);
    }
}
