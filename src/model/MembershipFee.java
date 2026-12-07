package model;

public class MembershipFee {
    private final int swimmerId;
    private double customFee;

    public MembershipFee(int swimmerId, double customFee) {
        this.swimmerId = swimmerId;
        this.customFee = customFee;
    }

    public int getSwimmerId() {
        return swimmerId;
    }

    public double getCustomFee() {
        return customFee;
    }

    public void setCustomFee(double customFee) {
        this.customFee = customFee;
    }

}
