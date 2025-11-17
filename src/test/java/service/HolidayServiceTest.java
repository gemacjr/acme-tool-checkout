package service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.Month;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("HolidayService Tests")
class HolidayServiceTest {
    private HolidayService holidayService;

    @BeforeEach
    void setUp() {
        holidayService = HolidayService.getInstance();
    }

    @Test
    @DisplayName("Should return singleton instance")
    void shouldReturnSingletonInstance() {
        HolidayService instance1 = HolidayService.getInstance();
        HolidayService instance2 = HolidayService.getInstance();
        assertSame(instance1, instance2);
    }

    @Nested
    @DisplayName("Independence Day Tests")
    class IndependenceDayTests {

        @Test
        @DisplayName("Should observe Independence Day on July 4th when it falls on a weekday")
        void shouldObserveIndependenceDayOnJuly4thWhenWeekday() {
            // July 4, 2019 was a Thursday
            LocalDate july4th2019 = LocalDate.of(2019, Month.JULY, 4);
            assertTrue(holidayService.isObservedHoliday(july4th2019));
        }

        @Test
        @DisplayName("Should observe Independence Day on Friday when July 4th is Saturday")
        void shouldObserveIndependenceDayOnFridayWhenSaturday() {
            // July 4, 2015 was a Saturday, observed on Friday July 3
            LocalDate july3rd2015 = LocalDate.of(2015, Month.JULY, 3);
            LocalDate july4th2015 = LocalDate.of(2015, Month.JULY, 4);

            assertTrue(holidayService.isObservedHoliday(july3rd2015));
            assertFalse(holidayService.isObservedHoliday(july4th2015));
        }

        @Test
        @DisplayName("Should observe Independence Day on Monday when July 4th is Sunday")
        void shouldObserveIndependenceDayOnMondayWhenSunday() {
            // July 4, 2021 was a Sunday, observed on Monday July 5
            LocalDate july4th2021 = LocalDate.of(2021, Month.JULY, 4);
            LocalDate july5th2021 = LocalDate.of(2021, Month.JULY, 5);

            assertFalse(holidayService.isObservedHoliday(july4th2021));
            assertTrue(holidayService.isObservedHoliday(july5th2021));
        }

        @Test
        @DisplayName("Should observe Independence Day on Friday July 3, 2020")
        void shouldObserveIndependenceDayOnFridayJuly3rd2020() {
            // July 4, 2020 was a Saturday, observed on Friday July 3
            LocalDate july3rd2020 = LocalDate.of(2020, Month.JULY, 3);
            assertTrue(holidayService.isObservedHoliday(july3rd2020));
        }

        @Test
        @DisplayName("Should not observe actual Independence Day when Saturday in 2020")
        void shouldNotObserveActualIndependenceDayWhenSaturday2020() {
            LocalDate july4th2020 = LocalDate.of(2020, Month.JULY, 4);
            assertFalse(holidayService.isObservedHoliday(july4th2020));
        }
    }

    @Nested
    @DisplayName("Labor Day Tests")
    class LaborDayTests {

        @Test
        @DisplayName("Should observe Labor Day on first Monday of September 2015")
        void shouldObserveLaborDayFirstMondaySeptember2015() {
            // First Monday of September 2015 is September 7
            LocalDate laborDay2015 = LocalDate.of(2015, Month.SEPTEMBER, 7);
            assertTrue(holidayService.isObservedHoliday(laborDay2015));
        }

        @Test
        @DisplayName("Should observe Labor Day on first Monday of September 2020")
        void shouldObserveLaborDayFirstMondaySeptember2020() {
            // First Monday of September 2020 is September 7
            LocalDate laborDay2020 = LocalDate.of(2020, Month.SEPTEMBER, 7);
            assertTrue(holidayService.isObservedHoliday(laborDay2020));
        }

        @Test
        @DisplayName("Should observe Labor Day on first Monday of September 2023")
        void shouldObserveLaborDayFirstMondaySeptember2023() {
            // First Monday of September 2023 is September 4
            LocalDate laborDay2023 = LocalDate.of(2023, Month.SEPTEMBER, 4);
            assertTrue(holidayService.isObservedHoliday(laborDay2023));
        }

        @Test
        @DisplayName("Should not observe second Monday of September as Labor Day")
        void shouldNotObserveSecondMondayOfSeptember() {
            // Second Monday of September 2023 is September 11
            LocalDate secondMonday = LocalDate.of(2023, Month.SEPTEMBER, 11);
            assertFalse(holidayService.isObservedHoliday(secondMonday));
        }

        @Test
        @DisplayName("Should not observe September 1st as Labor Day when not Monday")
        void shouldNotObserveSeptember1stWhenNotMonday() {
            // September 1, 2023 is a Friday
            LocalDate sept1st2023 = LocalDate.of(2023, Month.SEPTEMBER, 1);
            assertFalse(holidayService.isObservedHoliday(sept1st2023));
        }
    }

    @Nested
    @DisplayName("Non-Holiday Tests")
    class NonHolidayTests {

        @Test
        @DisplayName("Should not observe regular weekday as holiday")
        void shouldNotObserveRegularWeekday() {
            LocalDate regularDay = LocalDate.of(2023, Month.MARCH, 15);
            assertFalse(holidayService.isObservedHoliday(regularDay));
        }

        @Test
        @DisplayName("Should not observe weekend as holiday")
        void shouldNotObserveWeekendAsHoliday() {
            LocalDate saturday = LocalDate.of(2023, Month.JANUARY, 7);
            LocalDate sunday = LocalDate.of(2023, Month.JANUARY, 8);

            assertFalse(holidayService.isObservedHoliday(saturday));
            assertFalse(holidayService.isObservedHoliday(sunday));
        }

        @Test
        @DisplayName("Should not observe Christmas as holiday")
        void shouldNotObserveChristmas() {
            LocalDate christmas = LocalDate.of(2023, Month.DECEMBER, 25);
            assertFalse(holidayService.isObservedHoliday(christmas));
        }

        @Test
        @DisplayName("Should not observe Thanksgiving as holiday")
        void shouldNotObserveThanksgiving() {
            LocalDate thanksgiving = LocalDate.of(2023, Month.NOVEMBER, 23);
            assertFalse(holidayService.isObservedHoliday(thanksgiving));
        }
    }

    @Nested
    @DisplayName("Get Observed Holidays Tests")
    class GetObservedHolidaysTests {

        @Test
        @DisplayName("Should return exactly 2 holidays for 2020")
        void shouldReturnTwoHolidaysFor2020() {
            Set<LocalDate> holidays = holidayService.getObservedHolidays(2020);
            assertEquals(2, holidays.size());
        }

        @Test
        @DisplayName("Should return Independence Day and Labor Day for 2015")
        void shouldReturnCorrectHolidaysFor2015() {
            Set<LocalDate> holidays = holidayService.getObservedHolidays(2015);

            assertTrue(holidays.contains(LocalDate.of(2015, Month.JULY, 3))); // Observed Independence Day
            assertTrue(holidays.contains(LocalDate.of(2015, Month.SEPTEMBER, 7))); // Labor Day
            assertEquals(2, holidays.size());
        }

        @Test
        @DisplayName("Should return Independence Day and Labor Day for 2020")
        void shouldReturnCorrectHolidaysFor2020() {
            Set<LocalDate> holidays = holidayService.getObservedHolidays(2020);

            assertTrue(holidays.contains(LocalDate.of(2020, Month.JULY, 3))); // Observed Independence Day
            assertTrue(holidays.contains(LocalDate.of(2020, Month.SEPTEMBER, 7))); // Labor Day
            assertEquals(2, holidays.size());
        }

        @Test
        @DisplayName("Should handle year with Independence Day on Sunday")
        void shouldHandleYearWithIndependenceDayOnSunday() {
            // 2021: July 4 is Sunday, observed July 5
            Set<LocalDate> holidays = holidayService.getObservedHolidays(2021);

            assertTrue(holidays.contains(LocalDate.of(2021, Month.JULY, 5))); // Observed Independence Day
            assertTrue(holidays.contains(LocalDate.of(2021, Month.SEPTEMBER, 6))); // Labor Day
            assertEquals(2, holidays.size());
        }
    }

    @Nested
    @DisplayName("Edge Cases")
    class EdgeCaseTests {

        @Test
        @DisplayName("Should handle leap year correctly")
        void shouldHandleLeapYear() {
            LocalDate leapDay = LocalDate.of(2020, Month.FEBRUARY, 29);
            assertFalse(holidayService.isObservedHoliday(leapDay));
        }

        @Test
        @DisplayName("Should handle year boundaries")
        void shouldHandleYearBoundaries() {
            LocalDate newYearsDay = LocalDate.of(2023, Month.JANUARY, 1);
            LocalDate newYearsEve = LocalDate.of(2023, Month.DECEMBER, 31);

            assertFalse(holidayService.isObservedHoliday(newYearsDay));
            assertFalse(holidayService.isObservedHoliday(newYearsEve));
        }

        @Test
        @DisplayName("Should consistently calculate holidays across multiple calls")
        void shouldConsistentlyCalculateHolidays() {
            LocalDate date = LocalDate.of(2020, Month.JULY, 3);

            boolean result1 = holidayService.isObservedHoliday(date);
            boolean result2 = holidayService.isObservedHoliday(date);
            boolean result3 = holidayService.isObservedHoliday(date);

            assertTrue(result1);
            assertEquals(result1, result2);
            assertEquals(result2, result3);
        }
    }
}
