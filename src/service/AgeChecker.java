package service;

import java.time.LocalDate;
import java.time.Period;

public class AgeChecker {

    public int getAge(LocalDate birthday, LocalDate date) {
        return Period.between(birthday, date).getYears();
    }

    public boolean checkAge(LocalDate birthday) {
        return getAge(birthday, LocalDate.now()) >= 18;
    }
}
//wario &