package service;

import model.Club;
import model.MembershipFee;
import model.Swimmer;

import java.time.LocalDate;

public class MembershipFeeCalculator {

    private final AgeChecker ageChecker = new AgeChecker();

    public double calculateFee(Swimmer swimmer, LocalDate date) {
        int age = ageChecker.getAge(swimmer.getBirthDay(), date);

        if (!swimmer.isActive()) {
            if (age > 60) {
                return 375;
            }
            return 500;
        }

        if (age < 18) {
            return 1000;
        }

        if (age > 60) {
            return 1200;
        }

        return 1600;
    }

    public double calculateFee(Swimmer swimmer, Club club, LocalDate date) {
        MembershipFee customFee =
                club.findMembershipFeeById(swimmer.getSwimmerId());

        if (customFee != null) {
            return customFee.getCustomFee();
        }

        return calculateFee(swimmer, date);
    }

    public double calculateTotalRevenue(Club club, LocalDate date) {
        double totalRevenue = 0;

        for (Swimmer swimmer : club.getSwimmers()) {
            totalRevenue += calculateFee(swimmer, club, date);
        }

        return totalRevenue;
    }
}