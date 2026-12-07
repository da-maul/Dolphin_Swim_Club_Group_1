package actions.member;

import actions.Actable;
import model.Club;
import model.Swimmer;
import service.MembershipFeeCalculator;

import java.time.LocalDate;

public class MemberShowDebtAndFee implements Actable {

    private final MembershipFeeCalculator calculator =
            new MembershipFeeCalculator();

    @Override
    public void act(Club club) {
        IO.print("Enter swimmer ID: ");

        try {
            int swimmerId = Integer.parseInt(IO.readln().trim());

            Swimmer swimmer = club.findSwimmerById(swimmerId);

            if (swimmer == null) {
                IO.println("Swimmer not found.");
                return;
            }

            double fee = calculator.calculateFee(
                    swimmer, club, LocalDate.now());

            IO.println("Name: " + swimmer.getName());
            IO.println("Annual membership fee: " + fee + " DKK");
            IO.println("Outstanding debt: " + swimmer.getUnpaidDues() + " DKK");

        } catch (NumberFormatException e) {
            IO.println("Please enter a valid swimmer ID.");
        }
    }
}