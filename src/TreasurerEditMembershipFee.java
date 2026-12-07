public class TreasurerEditMembershipFee implements Actable {

    private final MembershipFeeCsvFileHandler fileHandler =
            new MembershipFeeCsvFileHandler();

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

            IO.println("Swimmer: " + swimmer.name);
            IO.print("Enter new annual membership fee: ");

            double customFee = Double.parseDouble(IO.readln().trim());

            if (!Double.isFinite(customFee) || customFee < 0) {
                IO.println("Invalid membership fee.");
                return;
            }

            club.updateMembershipFee(swimmerId, customFee);

            fileHandler.saveMembershipFees(
                    club.getCustomMembershipFees());

            IO.println("Membership fee updated to "
                    + customFee + " DKK.");

        } catch (NumberFormatException e) {
            IO.println("Please enter a valid number.");
        }
    }
}