package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ToolType Tests")
class ToolTypeTest {

    @Nested
    @DisplayName("Ladder Tests")
    class LadderTests {

        @Test
        @DisplayName("Should have correct daily charge for Ladder")
        void shouldHaveCorrectDailyChargeForLadder() {
            assertEquals(new BigDecimal("1.99"), ToolType.LADDER.getDailyCharge());
        }

        @Test
        @DisplayName("Ladder should charge on weekdays")
        void ladderShouldChargeOnWeekdays() {
            assertTrue(ToolType.LADDER.isWeekdayCharge());
        }

        @Test
        @DisplayName("Ladder should charge on weekends")
        void ladderShouldChargeOnWeekends() {
            assertTrue(ToolType.LADDER.isWeekendCharge());
        }

        @Test
        @DisplayName("Ladder should not charge on holidays")
        void ladderShouldNotChargeOnHolidays() {
            assertFalse(ToolType.LADDER.isHolidayCharge());
        }
    }

    @Nested
    @DisplayName("Chainsaw Tests")
    class ChainsawTests {

        @Test
        @DisplayName("Should have correct daily charge for Chainsaw")
        void shouldHaveCorrectDailyChargeForChainsaw() {
            assertEquals(new BigDecimal("1.49"), ToolType.CHAINSAW.getDailyCharge());
        }

        @Test
        @DisplayName("Chainsaw should charge on weekdays")
        void chainsawShouldChargeOnWeekdays() {
            assertTrue(ToolType.CHAINSAW.isWeekdayCharge());
        }

        @Test
        @DisplayName("Chainsaw should not charge on weekends")
        void chainsawShouldNotChargeOnWeekends() {
            assertFalse(ToolType.CHAINSAW.isWeekendCharge());
        }

        @Test
        @DisplayName("Chainsaw should charge on holidays")
        void chainsawShouldChargeOnHolidays() {
            assertTrue(ToolType.CHAINSAW.isHolidayCharge());
        }
    }

    @Nested
    @DisplayName("Jackhammer Tests")
    class JackhammerTests {

        @Test
        @DisplayName("Should have correct daily charge for Jackhammer")
        void shouldHaveCorrectDailyChargeForJackhammer() {
            assertEquals(new BigDecimal("2.99"), ToolType.JACKHAMMER.getDailyCharge());
        }

        @Test
        @DisplayName("Jackhammer should charge on weekdays")
        void jackhammerShouldChargeOnWeekdays() {
            assertTrue(ToolType.JACKHAMMER.isWeekdayCharge());
        }

        @Test
        @DisplayName("Jackhammer should not charge on weekends")
        void jackhammerShouldNotChargeOnWeekends() {
            assertFalse(ToolType.JACKHAMMER.isWeekendCharge());
        }

        @Test
        @DisplayName("Jackhammer should not charge on holidays")
        void jackhammerShouldNotChargeOnHolidays() {
            assertFalse(ToolType.JACKHAMMER.isHolidayCharge());
        }
    }

    @Nested
    @DisplayName("Comparison Tests")
    class ComparisonTests {

        @Test
        @DisplayName("Should have exactly 3 tool types")
        void shouldHaveExactly3ToolTypes() {
            ToolType[] toolTypes = ToolType.values();
            assertEquals(3, toolTypes.length);
        }

        @Test
        @DisplayName("Jackhammer should be most expensive")
        void jackhammerShouldBeMostExpensive() {
            assertTrue(ToolType.JACKHAMMER.getDailyCharge().compareTo(ToolType.LADDER.getDailyCharge()) > 0);
            assertTrue(ToolType.JACKHAMMER.getDailyCharge().compareTo(ToolType.CHAINSAW.getDailyCharge()) > 0);
        }

        @Test
        @DisplayName("Chainsaw should be least expensive")
        void chainsawShouldBeLeastExpensive() {
            assertTrue(ToolType.CHAINSAW.getDailyCharge().compareTo(ToolType.LADDER.getDailyCharge()) < 0);
            assertTrue(ToolType.CHAINSAW.getDailyCharge().compareTo(ToolType.JACKHAMMER.getDailyCharge()) < 0);
        }

        @Test
        @DisplayName("Only Ladder should charge on both weekdays and weekends")
        void onlyLadderShouldChargeOnBothWeekdaysAndWeekends() {
            assertTrue(ToolType.LADDER.isWeekdayCharge() && ToolType.LADDER.isWeekendCharge());
            assertFalse(ToolType.CHAINSAW.isWeekdayCharge() && ToolType.CHAINSAW.isWeekendCharge());
            assertFalse(ToolType.JACKHAMMER.isWeekdayCharge() && ToolType.JACKHAMMER.isWeekendCharge());
        }

        @Test
        @DisplayName("Only Chainsaw should charge on holidays")
        void onlyChainsawShouldChargeOnHolidays() {
            assertFalse(ToolType.LADDER.isHolidayCharge());
            assertTrue(ToolType.CHAINSAW.isHolidayCharge());
            assertFalse(ToolType.JACKHAMMER.isHolidayCharge());
        }

        @Test
        @DisplayName("All tool types should charge on weekdays")
        void allToolTypesShouldChargeOnWeekdays() {
            assertTrue(ToolType.LADDER.isWeekdayCharge());
            assertTrue(ToolType.CHAINSAW.isWeekdayCharge());
            assertTrue(ToolType.JACKHAMMER.isWeekdayCharge());
        }
    }

    @Nested
    @DisplayName("BigDecimal Precision Tests")
    class BigDecimalPrecisionTests {

        @Test
        @DisplayName("Daily charges should have 2 decimal places")
        void dailyChargesShouldHaveTwoDecimalPlaces() {
            assertEquals(2, ToolType.LADDER.getDailyCharge().scale());
            assertEquals(2, ToolType.CHAINSAW.getDailyCharge().scale());
            assertEquals(2, ToolType.JACKHAMMER.getDailyCharge().scale());
        }

        @Test
        @DisplayName("Daily charges should be positive")
        void dailyChargesShouldBePositive() {
            assertTrue(ToolType.LADDER.getDailyCharge().compareTo(BigDecimal.ZERO) > 0);
            assertTrue(ToolType.CHAINSAW.getDailyCharge().compareTo(BigDecimal.ZERO) > 0);
            assertTrue(ToolType.JACKHAMMER.getDailyCharge().compareTo(BigDecimal.ZERO) > 0);
        }

        @Test
        @DisplayName("Daily charges should be immutable")
        void dailyChargesShouldBeImmutable() {
            BigDecimal ladderCharge1 = ToolType.LADDER.getDailyCharge();
            BigDecimal ladderCharge2 = ToolType.LADDER.getDailyCharge();

            assertEquals(ladderCharge1, ladderCharge2);
        }
    }

    @Nested
    @DisplayName("Enum Behavior Tests")
    class EnumBehaviorTests {

        @Test
        @DisplayName("Should retrieve enum by name")
        void shouldRetrieveEnumByName() {
            assertEquals(ToolType.LADDER, ToolType.valueOf("LADDER"));
            assertEquals(ToolType.CHAINSAW, ToolType.valueOf("CHAINSAW"));
            assertEquals(ToolType.JACKHAMMER, ToolType.valueOf("JACKHAMMER"));
        }

        @Test
        @DisplayName("Should throw exception for invalid enum name")
        void shouldThrowExceptionForInvalidEnumName() {
            assertThrows(IllegalArgumentException.class, () -> ToolType.valueOf("INVALID"));
        }

        @Test
        @DisplayName("Should have correct ordinal values")
        void shouldHaveCorrectOrdinalValues() {
            assertEquals(0, ToolType.LADDER.ordinal());
            assertEquals(1, ToolType.CHAINSAW.ordinal());
            assertEquals(2, ToolType.JACKHAMMER.ordinal());
        }

        @Test
        @DisplayName("Should have correct names")
        void shouldHaveCorrectNames() {
            assertEquals("LADDER", ToolType.LADDER.name());
            assertEquals("CHAINSAW", ToolType.CHAINSAW.name());
            assertEquals("JACKHAMMER", ToolType.JACKHAMMER.name());
        }
    }
}
