import java.time.LocalDate;

public class MembershipFeeCalculator {

    private final AgeChecker ageChecker = new AgeChecker();

    public double calculateFee(Swimmer swimmer, LocalDate date) {
        int age = ageChecker.getAge(swimmer.birthDay, date);

        if (!swimmer.isActive) {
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
    public double calculateTotalRevenue(Club club, LocalDate date) {
        double totalRevenue = 0;

        for (Swimmer swimmer : club.getSwimmers()) {
            totalRevenue += calculateFee(swimmer, date);
        }

        return totalRevenue;
    }
}
