import java.util.ArrayList;

public class Initializer {
    //Initializer is the class that all data is initialized in, in the "initialize" class
    //this is very specifically to clean up Main and to make it have as few function calls
    //as possible

    public void initialize(){
        Club clubDolphin = new Club();
        SwimmerCsvFileHandler fileHandler = new SwimmerCsvFileHandler();
        ArrayList<Swimmer> swimmers = fileHandler.loadSwimmers();
        clubDolphin.loadSwimmers(swimmers);

        SwimResultCsvFileHandler resultFileHandler = new SwimResultCsvFileHandler();
        clubDolphin.loadSwimResults(resultFileHandler.loadSwimResults(clubDolphin));

        clubDolphin.loadSwimResults(resultFileHandler.loadSwimResults(clubDolphin));
        clubDolphin.updateSwimmerDisciplines();
        fileHandler.saveSwimmers(clubDolphin.getSwimmers());

        MembershipFeeCsvFileHandler membershipFeeFileHandler = new MembershipFeeCsvFileHandler();
        clubDolphin.loadMembershipFees(membershipFeeFileHandler.loadMembershipFees());

        UIElement consoleRoot = new UIElement("Root");
        ConsoleUI console = new ConsoleUI(clubDolphin, consoleRoot);
        UIElement ownerElem = new UIElement("Owner", consoleRoot);
        ownerElem.addChild("Show members", new CoachShowSwimmers());
        ownerElem.addChild("Register new swimmer", new SwimmerRegistration(clubDolphin, fileHandler));
        ownerElem.addChild("Edit member details", new SwimmerEditing(fileHandler));
        //add owner children here
        UIElement treasurerElem = new UIElement("Treasurer", consoleRoot);
        treasurerElem.addChild("Show expected revenue", new TreasurerShowRevenue());
        treasurerElem.addChild("Show swimmers in debt", new TreasurerShowDebt());
        treasurerElem.addChild("Edit membership fee", new TreasurerEditMembershipFee());
        //add treasurer children here
        UIElement coachElem = new UIElement("Coach", consoleRoot);
        coachElem.addChild("Show junior team", new CoachShowJuniorTeam());
        coachElem.addChild("Show senior team", new CoachShowSeniorTeam());
        //add coach children here
        UIElement memberElem = new UIElement("Member", consoleRoot);
        memberElem.addChild("Show my debt and fee", new MemberShowDebtAndFee());
        memberElem.addChild("Edit my details", new SwimmerEditing(fileHandler));
        memberElem.addChild("Show my swim results", new MemberShowSwimResults());
        memberElem.addChild("Show my best times", new MemberShowBestTimes());
        console.run();
    }
}
//wario &
