package app;

import actions.coach.*;
import actions.member.MemberShowBestTimes;
import actions.member.MemberShowDebtAndFee;
import actions.member.MemberShowSwimResults;
import actions.owner.OwnerViewSwimmerInfoByID;
import actions.owner.SwimmerEditing;
import actions.owner.SwimmerRegistration;
import actions.treasurer.TreasurerEditMembershipFee;
import actions.treasurer.TreasurerShowDebt;
import actions.treasurer.TreasurerShowRevenue;
import model.Club;
import model.Swimmer;
import persistence.MembershipFeeCsvFileHandler;
import persistence.SwimResultCsvFileHandler;
import persistence.SwimmerCsvFileHandler;
import ui.ConsoleUI;
import ui.UIElement;

import java.util.ArrayList;

public class Initializer {
    //app.Initializer is the class that all data is initialized in, in the "initialize" class
    //this is very specifically to clean up Main and to make it have as few function calls
    //as possible

    public void initialize(){
        //creates new club object
        Club clubDolphin = new Club();
        //load Swimmers from CSV files
        SwimmerCsvFileHandler fileHandler = new SwimmerCsvFileHandler();
        ArrayList<Swimmer> swimmers = fileHandler.loadSwimmers();
        clubDolphin.loadSwimmers(swimmers);
        //load SwimResults from CSV files
        clubDolphin.loadSwimmers(swimmers);

        SwimResultCsvFileHandler resultFileHandler = new SwimResultCsvFileHandler();
        clubDolphin.loadSwimResults(resultFileHandler.loadSwimResults(clubDolphin));
        //load MembershipFees from CSV files

        clubDolphin.loadSwimResults(resultFileHandler.loadSwimResults(clubDolphin));
        clubDolphin.updateSwimmerDisciplines();
        fileHandler.saveSwimmers(clubDolphin.getSwimmers());

        MembershipFeeCsvFileHandler membershipFeeFileHandler = new MembershipFeeCsvFileHandler();
        clubDolphin.loadMembershipFees(membershipFeeFileHandler.loadMembershipFees());
        //initialize UI
        UIElement consoleRoot = new UIElement("Root");
        ConsoleUI console = new ConsoleUI(clubDolphin, consoleRoot);
        //creating UI tree
        UIElement ownerElem = new UIElement("Owner", consoleRoot);
        ownerElem.addChild("Show members", new CoachShowSwimmers());
        ownerElem.addChild("Register new swimmer", new SwimmerRegistration(clubDolphin, fileHandler));
        ownerElem.addChild("See member details by ID", new OwnerViewSwimmerInfoByID());
        ownerElem.addChild("Edit member details", new SwimmerEditing(fileHandler));
        //add owner children here ^
        UIElement treasurerElem = new UIElement("Treasurer", consoleRoot);
        treasurerElem.addChild("Show expected revenue", new TreasurerShowRevenue());
        treasurerElem.addChild("Show swimmers in debt", new TreasurerShowDebt());
        treasurerElem.addChild("Edit membership fee", new TreasurerEditMembershipFee());
        //add treasurer children here ^
        UIElement coachElem = new UIElement("Coach", consoleRoot);
        coachElem.addChild("Show all swimmers", new CoachShowSwimmers());
        coachElem.addChild("Show swimmer info by ID", new OwnerViewSwimmerInfoByID());
        coachElem.addChild("Show junior team", new CoachShowJuniorTeam());
        coachElem.addChild("Show senior team", new CoachShowSeniorTeam());
        coachElem.addChild("Show 5 best times in all disciplines", new CoachShowFiveBestTimesByDiscipline());
        coachElem.addChild("Record swim times", new CoachAddTimeToSwimmer());
        //add coach children here ^
        UIElement memberElem = new UIElement("Member", consoleRoot);
        memberElem.addChild("Show my debt and fee", new MemberShowDebtAndFee());
        memberElem.addChild("Show my swim results", new MemberShowSwimResults());
        memberElem.addChild("Show my best times", new MemberShowBestTimes());
        memberElem.addChild("Edit my details", new SwimmerEditing(fileHandler));
        //add swimmer children here ^
        console.run();
    }
}
//wario &
