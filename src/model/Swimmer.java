package model;

import java.time.LocalDate;
import java.util.ArrayList;
//Swimmer holds all data regarding members of the swim club
//remember to NOT store derived statistics like age or membership fee

//In other classes, please refer to SWIMMERS as SWIMMERS and NOT MEMBERS
public class Swimmer {

    private LocalDate birthDay;
    private String name;
    private boolean isCompetitive;
    private boolean isActive;
    private ArrayList<Discipline> disciplines = new ArrayList<>();
    private double unpaidDues;
    private Coach coach;
    private int swimmerId;

    //constructor for noncompetitive swimmer
    public Swimmer(int swimmerId, String name, LocalDate birthDay){
        this.swimmerId = swimmerId; this.name = name; this.birthDay = birthDay;
        isActive = true; isCompetitive = false;
    }
    //constructor for competitive swimmer
    public Swimmer(int swimmerId, String name, LocalDate birthDay, Coach coach){
        this.swimmerId = swimmerId; this.name = name; this.birthDay = birthDay;
        this.coach = coach;
        isActive = true; isCompetitive = true;
    }

  public int getSwimmerId() {
        return swimmerId;
    }
    private String displayDisciplines(){
        //this may be dumb
        StringBuilder returnString;
        if (getDisciplines() != null){
            returnString = new StringBuilder(", disciplines: ");
            for (Discipline discipline : getDisciplines()){
                returnString.append(discipline+", ");
            }
            return returnString.toString();
        }
        else return "";
    }

    private String displayDues(){
        if (getUnpaidDues() > 0){
            return """
                    owes: $%.2f
                    """.formatted(getUnpaidDues());
        }
        else return "";
    }
//Allows the details to be changed without changing the swimmer ID
    //TODO add method to be able to add/remove disciplines to the swimmer

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDay = birthDate;
    }

    public void setActive(boolean active) {
        this.isActive = active;
    }

    public void setCompetitive(boolean competitive) {
        this.isCompetitive = competitive;
    }

    @Override
    public String toString() {
        //this is very dumb and hacked together
        return getSwimmerId() +": "+ getName();
    }
    public void addDiscipline(Discipline discipline) {
        if (!getDisciplines().contains(discipline)) {
            getDisciplines().add(discipline);
        }
    }
    public void setUnpaidDues(double unpaidDues) {
        this.unpaidDues = unpaidDues;
    }

    public void setDisciplines(ArrayList<Discipline> disciplines) {
        this.disciplines = disciplines;
    }
    public LocalDate getBirthDay() {
        return birthDay;
    }

    public String getName() {
        return name;
    }

    public boolean isCompetitive() {
        return isCompetitive;
    }

    public boolean isActive() {
        return isActive;
    }

    public ArrayList<Discipline> getDisciplines() {
        return disciplines;
    }

    public double getUnpaidDues() {
        return unpaidDues;
    }

    public Coach getCoach() {
        return coach;
    }
}
//Wario &