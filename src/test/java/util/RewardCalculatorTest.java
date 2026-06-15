package util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RewardCalculatorTest {

    private final RewardCalculator calculator =
            new RewardCalculator();

    @Test
    void shouldReturn90PointsFor120Dollars() {

        int rewards =
                calculator.calculateRewards(120);

        assertEquals(90, rewards);
    }

    @Test
    void shouldThrowExceptionWhenAmountNegative() {

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateRewards(-10)
        );
    }

}