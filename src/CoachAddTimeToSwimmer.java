import java.util.ArrayList;

public class CoachAddTimeToSwimmer implements Actable{


    private void addSwimmerTime(Club club){
        ArrayList<SwimResult> swimResults = club.getSwimResults();
        ArrayList<Event> events = getEventsFromResultsList(swimResults);

        //prompts user which event to add a time to (either new/old event)
        //probably should be its own method but IDC
        boolean isCompetitive = readBoolean("Is this a training time or a competitive event? (yes/no)");
        boolean newEvent = readBoolean("Adding times to new event? (yes/no)");
        Event eventToAdd;
        if (!isCompetitive){
            eventToAdd = new Event("training");
        }
        if (newEvent){
            while (true) {
                IO.print("Enter new event name: ");
                String name = IO.readln().trim();

                if (!name.isEmpty()) {
                    eventToAdd= new Event(name);
                }

                IO.println("Event name cannot be empty.");
            }
        }
        else {
            eventToAdd = searchEventByName(events);
            if (eventToAdd.equals(null)){
                return;
            }
        }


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
                IO.println("Event name cannot be empty.");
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
    @Override
    public void act(Club club) {
        Actable.super.act(club);
    }
}
