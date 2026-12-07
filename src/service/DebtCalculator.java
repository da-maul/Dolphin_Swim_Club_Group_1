package service;

import model.Club;
import model.Swimmer;

import java.util.ArrayList;

public class DebtCalculator {

    public ArrayList<Swimmer> getSwimmersInDebt(Club club) {
        ArrayList<Swimmer> swimmersInDebt = new ArrayList<>();

        for (Swimmer swimmer : club.getSwimmers()) {
            if (swimmer.getUnpaidDues() > 0) {
                swimmersInDebt.add(swimmer);
            }
        }

        return swimmersInDebt;
    }

    public double calculateTotalDebt(Club club) {
        double totalDebt = 0;

        for (Swimmer swimmer : getSwimmersInDebt(club)) {
            totalDebt += swimmer.getUnpaidDues();
        }

        return totalDebt;
    }
}