package persistence;

import model.MembershipFee;

import java.nio.file.*;
import java.util.ArrayList;
import java.io.IOException;

public class MembershipFeeCsvFileHandler {

    private final Path filePath = Path.of("data/membershipFee.csv");
    private final MembershipFeeCsvMapper mapper = new MembershipFeeCsvMapper();

    public void saveMembershipFees(ArrayList<MembershipFee> fees) {
        ArrayList<String> lines = new ArrayList<>();

        lines.add("swimmerId,customFee");

        for (MembershipFee fee : fees) {
            lines.add(mapper.toCsv(fee));
        }

        try {
            Files.write(filePath, lines);
        } catch (IOException e) {
            IO.println("Could not save membership fees.");
        }
    }

    public ArrayList<MembershipFee> loadMembershipFees() {
        ArrayList<MembershipFee> fees = new ArrayList<>();

        if (!Files.exists(filePath)) {
            return fees;
        }

        try {
            var lines = Files.readAllLines(filePath);

            for (int i = 1; i < lines.size(); i++) {
                fees.add(mapper.fromCsv(lines.get(i)));
            }

        } catch (IOException e) {
            IO.println("Could not load membership fees.");
        }

        return fees;
    }
}