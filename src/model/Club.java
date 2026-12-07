package model;
import service.AgeChecker;
import java.util.Comparator;
import java.util.ArrayList;

public class Club {
    //Club is responsible for holding all "soft" (unsaved) user data which is operated on by actions.Actable classes
    private ArrayList<Swimmer> swimmers;
    private ArrayList<Coach> coaches;
    private ArrayList<SwimResult> swimResults;
    private ArrayList<MembershipFee> customMembershipFees;
    private int nextSwimmerId;
    private AgeChecker ageChecker;

    public Club() {
        swimmers = new ArrayList<>();
        coaches = new ArrayList<>();
        swimResults = new ArrayList<>();
        customMembershipFees = new ArrayList<>();
        //TODO have Club read data from CSV files when initializing the program
        nextSwimmerId = 1001;
        ageChecker = new AgeChecker();
    }

    public void registerSwimmer(Swimmer swimmer) {
        swimmers.add(swimmer);
    }
    public void addCoach(Coach coach){
        coaches.add(coach);
    }
    public void deleteCoach(Coach coach){
        coaches.remove(coach);
    }

    public void loadSwimmers(ArrayList<Swimmer> swimmers) {
        this.swimmers = new ArrayList<>(swimmers);
    }
    public void loadSwimResults(ArrayList<SwimResult> swimResults) {
        this.swimResults = new ArrayList<>(swimResults);
    }

    //getters
    public ArrayList<Swimmer> getSwimmers() { return new ArrayList<>(swimmers);}
    public ArrayList<Coach> getCoaches() {return coaches;}
    public ArrayList<SwimResult> getSwimResults() {return swimResults;}
    public ArrayList<MembershipFee> getCustomMembershipFees() {return customMembershipFees;}

    public Swimmer findSwimmerById(int swimmerId) {
        for (Swimmer swimmer : swimmers) {
            if (swimmer.getSwimmerId() == swimmerId) {
                return swimmer;
            }
        }
        return null;
    }
    public MembershipFee findMembershipFeeById(int swimmerId) {
        for (MembershipFee fee : customMembershipFees) {
            if (fee.getSwimmerId() == swimmerId) {
                return fee;
            }
        }
        return null;
    }
    public void updateMembershipFee(int swimmerId, double customFee) {
        MembershipFee fee = findMembershipFeeById(swimmerId);

        if (fee == null) {
            customMembershipFees.add(
                    new MembershipFee(swimmerId, customFee)
            );
        } else {
            fee.setCustomFee(customFee);
        }
    }
    public void loadMembershipFees(ArrayList<MembershipFee> fees) {
        this.customMembershipFees = new ArrayList<>(fees);
    }
    public void updateSwimmerDisciplines() {
        for (SwimResult result : swimResults) {
            result.swimmer().addDiscipline(result.discipline());
        }
    }
    public ArrayList<Swimmer> getJuniorSwimmers() {
        ArrayList<Swimmer> juniorSwimmers = new ArrayList<>();

        for (Swimmer swimmer : swimmers) {
            if (swimmer.isCompetitive() && swimmer.isActive()
                    && !ageChecker.checkAge(swimmer.getBirthDay())) {
                juniorSwimmers.add(swimmer);
            }
        }

        return juniorSwimmers;
    }
    public ArrayList<Swimmer> getSeniorSwimmers() {
        ArrayList<Swimmer> seniorSwimmers = new ArrayList<>();

        for (Swimmer swimmer : swimmers) {
            if (swimmer.isCompetitive() && swimmer.isActive()
                    && ageChecker.checkAge(swimmer.getBirthDay())) {
                seniorSwimmers.add(swimmer);
            }
        }

        return seniorSwimmers;
    }
    public ArrayList<SwimResult> getSwimResultsByDiscipline(
            int swimmerId, Discipline discipline) {

        ArrayList<SwimResult> results = new ArrayList<>();

        for (SwimResult result : swimResults) {
            if (result.swimmer().getSwimmerId() == swimmerId
                    && result.discipline() == discipline) {
                results.add(result);
            }
        }

        results.sort(Comparator.comparing(SwimResult::date));

        return results;
    }


}
//wario & Wa