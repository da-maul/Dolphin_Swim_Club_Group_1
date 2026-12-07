package actions.treasurer;

import actions.Actable;
import model.Club;
import service.MembershipFeeCalculator;

import java.time.LocalDate;

public class TreasurerShowRevenue implements Actable {

    private final MembershipFeeCalculator calculator =
            new MembershipFeeCalculator();

    @Override
    public void act(Club club) {
        double totalRevenue = calculator.calculateTotalRevenue(
                club, LocalDate.now());

        IO.println("Expected annual membership revenue: "
                + totalRevenue + " DKK");
    }
}