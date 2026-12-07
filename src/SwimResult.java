import java.time.Duration;
import java.time.LocalDate;

//swim results tabulate information regarding a particular training/competition time
//including the swimmer, competition, and if the time was during training or
//a competition
public record SwimResult(
        LocalDate date,
        boolean isCompetitive,
        Discipline discipline,
        Event event,
        Swimmer swimmer,
        int placement,
        double time
) {

    @Override
    public String toString() {
        return discipline.toString()+": "+swimmer.name+", ID:"+swimmer.getSwimmerId()+", "+event+": "+time+" place: "+placement;
    }
}
//Wario &