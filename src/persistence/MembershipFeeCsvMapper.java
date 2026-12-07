package persistence;

import model.MembershipFee;

public class MembershipFeeCsvMapper {

    public String toCsv(MembershipFee fee) {
        return fee.getSwimmerId() + "," + fee.getCustomFee();
    }

    public MembershipFee fromCsv(String line) {
        String[] parts = line.split(",");

        int swimmerId = Integer.parseInt(parts[0]);
        double customFee = Double.parseDouble(parts[1]);

        return new MembershipFee(swimmerId, customFee);
    }
}