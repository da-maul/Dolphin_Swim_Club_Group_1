import model.Swimmer;
import org.junit.jupiter.api.Test;
import service.MembershipFeeCalculator;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MembershipFeeTest {
    private final MembershipFeeCalculator calculator =
            new MembershipFeeCalculator();

    private final LocalDate date = LocalDate.of(2026, 12, 7);
    @Test
    void testYouthMembershipFee() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(17));

        assertEquals(1000.0, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testAdultMembershipFee() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(30));

        assertEquals(1600.0, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testSeniorMembershipFee() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(70));

        assertEquals(1200.0, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testPassiveMembershipFee() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(30));
        swimmer.setActive(false);

        assertEquals(500, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testPassiveMembershipFee2() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(17));
        swimmer.setActive(false);

        assertEquals(500, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testPassiveSeniorMembershipFee() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(61));
        swimmer.setActive(false);

        assertEquals(375, calculator.calculateFee(swimmer, date));
    }

    @Test
    void testAge18() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(18));

        assertEquals(1600.0, calculator.calculateFee(swimmer, date));
    }
    @Test
    void testAge60() {
        Swimmer swimmer = new Swimmer(1001, "Test", date.minusYears(60));

        assertEquals(1600.0, calculator.calculateFee(swimmer, date));
    }
}