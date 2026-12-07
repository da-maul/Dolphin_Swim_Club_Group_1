package actions.treasurer;

import actions.Actable;
import model.Club;
import model.Swimmer;
import service.DebtCalculator;

import java.util.ArrayList;

public class TreasurerShowDebt implements Actable {

    private final DebtCalculator calculator = new DebtCalculator();

    @Override
    public void act(Club club) {
        ArrayList<Swimmer> swimmersInDebt =
                calculator.getSwimmersInDebt(club);

        if (swimmersInDebt.isEmpty()) {
            IO.println("No swimmers in debt.");
            return;
        }

        IO.println("=== Swimmers in debt ===");

        for (Swimmer swimmer : swimmersInDebt) {
            IO.println(swimmer.getSwimmerId() + ": "
                    + swimmer.getName() + " - "
                    + swimmer.getUnpaidDues() + " DKK");
        }

        IO.println("Total debt: "
                + calculator.calculateTotalDebt(club) + " DKK");
    }
}