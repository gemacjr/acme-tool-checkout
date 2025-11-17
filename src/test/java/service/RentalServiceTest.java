package service;

import exception.InvalidDiscountPercentException;
import exception.InvalidRentalDaysException;
import model.RentalAgreement;
import model.ToolType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RentalService Tests")
class RentalServiceTest {
    private RentalService rentalService;

    @BeforeEach
    void setUp() {
        rentalService = new RentalService();
    }

    @Nested
    @DisplayName("Validation Tests")
    class ValidationTests {

        @Test
        @DisplayName("Should throw exception when rental days is 0")
        void shouldThrowExceptionWhenRentalDaysIsZero() {
            InvalidRentalDaysException exception = assertThrows(
                    InvalidRentalDaysException.class,
                    () -> rentalService.checkout("LADW", 0, 10, LocalDate.of(2020, Month.JULY, 2))
            );
            assertTrue(exception.getMessage().contains("must be 1 or greater"));
        }

        @Test
        @DisplayName("Should throw exception when rental days is negative")
        void shouldThrowExceptionWhenRentalDaysIsNegative() {
            assertThrows(
                    InvalidRentalDaysException.class,
                    () -> rentalService.checkout("LADW", -5, 10, LocalDate.of(2020, Month.JULY, 2))
            );
        }

        @Test
        @DisplayName("Should throw exception when discount percent is negative")
        void shouldThrowExceptionWhenDiscountPercentIsNegative() {
            InvalidDiscountPercentException exception = assertThrows(
                    InvalidDiscountPercentException.class,
                    () -> rentalService.checkout("LADW", 5, -1, LocalDate.of(2020, Month.JULY, 2))
            );
            assertTrue(exception.getMessage().contains("0-100"));
        }

        @Test
        @DisplayName("Should throw exception when discount percent is 101")
        void shouldThrowExceptionWhenDiscountPercentIs101() {
            assertThrows(
                    InvalidDiscountPercentException.class,
                    () -> rentalService.checkout("JAKR", 5, 101, LocalDate.of(2015, Month.SEPTEMBER, 3))
            );
        }

        @ParameterizedTest
        @ValueSource(ints = {0, 1, 50, 99, 100})
        @DisplayName("Should accept valid discount percentages")
        void shouldAcceptValidDiscountPercentages(int discount) {
            assertDoesNotThrow(
                    () -> rentalService.checkout("LADW", 1, discount, LocalDate.of(2020, Month.JULY, 2))
            );
        }

        @Test
        @DisplayName("Should throw exception when tool code is invalid")
        void shouldThrowExceptionWhenToolCodeIsInvalid() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> rentalService.checkout("INVALID", 5, 10, LocalDate.of(2020, Month.JULY, 2))
            );
            assertTrue(exception.getMessage().contains("Tool code not found"));
        }
    }

    @Nested
    @DisplayName("Test Scenarios from Specification")
    class SpecificationTests {

        @Test
        @DisplayName("Test 1: JAKR with 101% discount should fail")
        void test1InvalidDiscount() {
            assertThrows(
                    InvalidDiscountPercentException.class,
                    () -> rentalService.checkout("JAKR", 5, 101, LocalDate.of(2015, Month.SEPTEMBER, 3))
            );
        }

        @Test
        @DisplayName("Test 2: LADW - 3 days from 7/2/20 with 10% discount")
        void test2LadderIndependenceDayWeekend() {
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 3, 10, LocalDate.of(2020, Month.JULY, 2)
            );

            assertEquals("LADW", agreement.toolCode());
            assertEquals(ToolType.LADDER, agreement.toolType());
            assertEquals("Werner", agreement.toolBrand());
            assertEquals(3, agreement.rentalDays());
            assertEquals(LocalDate.of(2020, Month.JULY, 2), agreement.checkoutDate());
            assertEquals(LocalDate.of(2020, Month.JULY, 5), agreement.dueDate());
            assertEquals(new BigDecimal("1.99"), agreement.dailyRentalCharge());
            assertEquals(2, agreement.chargeDays()); // 7/3 (observed holiday) not charged, 7/4-7/5 charged
            assertEquals(new BigDecimal("3.98"), agreement.preDiscountCharge());
            assertEquals(10, agreement.discountPercent());
            assertEquals(new BigDecimal("0.40"), agreement.discountAmount());
            assertEquals(new BigDecimal("3.58"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Test 3: CHNS - 5 days from 7/2/15 with 25% discount")
        void test3ChainsawIndependenceDay() {
            RentalAgreement agreement = rentalService.checkout(
                    "CHNS", 5, 25, LocalDate.of(2015, Month.JULY, 2)
            );

            assertEquals("CHNS", agreement.toolCode());
            assertEquals(ToolType.CHAINSAW, agreement.toolType());
            assertEquals("Stihl", agreement.toolBrand());
            assertEquals(5, agreement.rentalDays());
            assertEquals(LocalDate.of(2015, Month.JULY, 2), agreement.checkoutDate());
            assertEquals(LocalDate.of(2015, Month.JULY, 7), agreement.dueDate());
            assertEquals(new BigDecimal("1.49"), agreement.dailyRentalCharge());
            assertEquals(3, agreement.chargeDays()); // Weekends not charged
            assertEquals(new BigDecimal("4.47"), agreement.preDiscountCharge());
            assertEquals(25, agreement.discountPercent());
            assertEquals(new BigDecimal("1.12"), agreement.discountAmount());
            assertEquals(new BigDecimal("3.35"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Test 4: JAKD - 6 days from 9/3/15 with 0% discount")
        void test4JackhammerLaborDay() {
            RentalAgreement agreement = rentalService.checkout(
                    "JAKD", 6, 0, LocalDate.of(2015, Month.SEPTEMBER, 3)
            );

            assertEquals("JAKD", agreement.toolCode());
            assertEquals(ToolType.JACKHAMMER, agreement.toolType());
            assertEquals("DeWalt", agreement.toolBrand());
            assertEquals(6, agreement.rentalDays());
            assertEquals(LocalDate.of(2015, Month.SEPTEMBER, 3), agreement.checkoutDate());
            assertEquals(LocalDate.of(2015, Month.SEPTEMBER, 9), agreement.dueDate());
            assertEquals(new BigDecimal("2.99"), agreement.dailyRentalCharge());
            assertEquals(3, agreement.chargeDays()); // Only weekdays, no weekends or holidays
            assertEquals(new BigDecimal("8.97"), agreement.preDiscountCharge());
            assertEquals(0, agreement.discountPercent());
            assertEquals(new BigDecimal("0.00"), agreement.discountAmount());
            assertEquals(new BigDecimal("8.97"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Test 5: JAKR - 9 days from 7/2/15 with 0% discount")
        void test5JackhammerLongRental() {
            RentalAgreement agreement = rentalService.checkout(
                    "JAKR", 9, 0, LocalDate.of(2015, Month.JULY, 2)
            );

            assertEquals("JAKR", agreement.toolCode());
            assertEquals(ToolType.JACKHAMMER, agreement.toolType());
            assertEquals("Ridgid", agreement.toolBrand());
            assertEquals(9, agreement.rentalDays());
            assertEquals(LocalDate.of(2015, Month.JULY, 2), agreement.checkoutDate());
            assertEquals(LocalDate.of(2015, Month.JULY, 11), agreement.dueDate());
            assertEquals(new BigDecimal("2.99"), agreement.dailyRentalCharge());
            assertEquals(5, agreement.chargeDays());
            assertEquals(new BigDecimal("14.95"), agreement.preDiscountCharge());
            assertEquals(0, agreement.discountPercent());
            assertEquals(new BigDecimal("0.00"), agreement.discountAmount());
            assertEquals(new BigDecimal("14.95"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Test 6: JAKR - 4 days from 7/2/20 with 50% discount")
        void test6JackhammerFiftyPercentDiscount() {
            RentalAgreement agreement = rentalService.checkout(
                    "JAKR", 4, 50, LocalDate.of(2020, Month.JULY, 2)
            );

            assertEquals("JAKR", agreement.toolCode());
            assertEquals(ToolType.JACKHAMMER, agreement.toolType());
            assertEquals("Ridgid", agreement.toolBrand());
            assertEquals(4, agreement.rentalDays());
            assertEquals(LocalDate.of(2020, Month.JULY, 2), agreement.checkoutDate());
            assertEquals(LocalDate.of(2020, Month.JULY, 6), agreement.dueDate());
            assertEquals(new BigDecimal("2.99"), agreement.dailyRentalCharge());
            assertEquals(1, agreement.chargeDays()); // Only 7/6 is a weekday
            assertEquals(new BigDecimal("2.99"), agreement.preDiscountCharge());
            assertEquals(50, agreement.discountPercent());
            assertEquals(new BigDecimal("1.50"), agreement.discountAmount());
            assertEquals(new BigDecimal("1.49"), agreement.finalCharge());
        }
    }

    @Nested
    @DisplayName("Chargeable Days Calculation Tests")
    class ChargeableDaysTests {

        @Test
        @DisplayName("Should not charge on checkout day")
        void shouldNotChargeOnCheckoutDay() {
            // 1 day rental starting Monday
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 1, 0, LocalDate.of(2023, Month.JANUARY, 2)
            );
            assertEquals(1, agreement.chargeDays()); // Only charges for 1/3
        }

        @Test
        @DisplayName("Ladder should charge on weekends")
        void ladderShouldChargeOnWeekends() {
            // Friday to Monday - includes Saturday and Sunday
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 3, 0, LocalDate.of(2023, Month.JANUARY, 6)
            );
            assertEquals(3, agreement.chargeDays()); // Sat, Sun, Mon all charged
        }

        @Test
        @DisplayName("Chainsaw should not charge on weekends")
        void chainsawShouldNotChargeOnWeekends() {
            // Friday to Monday - excludes Saturday and Sunday
            RentalAgreement agreement = rentalService.checkout(
                    "CHNS", 3, 0, LocalDate.of(2023, Month.JANUARY, 6)
            );
            assertEquals(1, agreement.chargeDays()); // Only Monday charged
        }

        @Test
        @DisplayName("Jackhammer should not charge on weekends")
        void jackhammerShouldNotChargeOnWeekends() {
            // Friday to Monday
            RentalAgreement agreement = rentalService.checkout(
                    "JAKR", 3, 0, LocalDate.of(2023, Month.JANUARY, 6)
            );
            assertEquals(1, agreement.chargeDays()); // Only Monday charged
        }

        @Test
        @DisplayName("Chainsaw should charge on holidays")
        void chainsawShouldChargeOnHolidays() {
            // Rental includes observed July 4th (Monday July 5, 2021 when July 4 was Sunday)
            // Chainsaw charges on weekdays and holidays, not weekends
            RentalAgreement agreement = rentalService.checkout(
                    "CHNS", 5, 0, LocalDate.of(2021, Month.JULY, 2)
            );
            // 7/3 (Sat - not charged), 7/4 (Sun - not charged), 7/5 (Mon holiday - charged),
            // 7/6 (Tue - charged), 7/7 (Wed - charged)
            assertEquals(3, agreement.chargeDays());
        }

        @Test
        @DisplayName("Ladder should not charge on holidays")
        void ladderShouldNotChargeOnHolidays() {
            // Rental includes observed July 4th (Friday July 3rd in 2020)
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 1, 0, LocalDate.of(2020, Month.JULY, 2)
            );
            assertEquals(0, agreement.chargeDays()); // 7/3 is observed holiday, not charged
        }
    }

    @Nested
    @DisplayName("Pricing Calculation Tests")
    class PricingTests {

        @Test
        @DisplayName("Should calculate pricing correctly with 100% discount")
        void shouldCalculatePricingWith100PercentDiscount() {
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 5, 100, LocalDate.of(2023, Month.JANUARY, 2)
            );

            BigDecimal preDiscount = new BigDecimal("1.99").multiply(BigDecimal.valueOf(5));
            assertEquals(preDiscount.setScale(2, java.math.RoundingMode.HALF_UP), agreement.preDiscountCharge());
            assertEquals(preDiscount.setScale(2, java.math.RoundingMode.HALF_UP), agreement.discountAmount());
            assertEquals(new BigDecimal("0.00"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Should round discount amount correctly")
        void shouldRoundDiscountAmountCorrectly() {
            // Create a scenario that tests rounding
            RentalAgreement agreement = rentalService.checkout(
                    "CHNS", 3, 33, LocalDate.of(2023, Month.JANUARY, 2)
            );

            // 3 weekdays * 1.49 = 4.47
            // 33% of 4.47 = 1.4751 -> should round to 1.48
            assertEquals(new BigDecimal("4.47"), agreement.preDiscountCharge());
            assertEquals(new BigDecimal("1.48"), agreement.discountAmount());
            assertEquals(new BigDecimal("2.99"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Should handle zero charge days")
        void shouldHandleZeroChargeDays() {
            // Jackhammer rented over a weekend only
            RentalAgreement agreement = rentalService.checkout(
                    "JAKR", 2, 0, LocalDate.of(2023, Month.JANUARY, 6) // Friday
            );

            assertEquals(0, agreement.chargeDays()); // Saturday and Sunday not charged
            assertEquals(new BigDecimal("0.00"), agreement.preDiscountCharge());
            assertEquals(new BigDecimal("0.00"), agreement.discountAmount());
            assertEquals(new BigDecimal("0.00"), agreement.finalCharge());
        }
    }

    @Nested
    @DisplayName("All Tool Types Tests")
    class AllToolTypesTests {

        @Test
        @DisplayName("Should checkout chainsaw successfully")
        void shouldCheckoutChainsawSuccessfully() {
            RentalAgreement agreement = rentalService.checkout(
                    "CHNS", 5, 0, LocalDate.of(2023, Month.JANUARY, 2)
            );

            assertEquals("CHNS", agreement.toolCode());
            assertEquals("Stihl", agreement.toolBrand());
            assertEquals(ToolType.CHAINSAW, agreement.toolType());
        }

        @Test
        @DisplayName("Should checkout ladder successfully")
        void shouldCheckoutLadderSuccessfully() {
            RentalAgreement agreement = rentalService.checkout(
                    "LADW", 5, 0, LocalDate.of(2023, Month.JANUARY, 2)
            );

            assertEquals("LADW", agreement.toolCode());
            assertEquals("Werner", agreement.toolBrand());
            assertEquals(ToolType.LADDER, agreement.toolType());
        }

        @Test
        @DisplayName("Should checkout DeWalt jackhammer successfully")
        void shouldCheckoutDeWaltJackhammerSuccessfully() {
            RentalAgreement agreement = rentalService.checkout(
                    "JAKD", 5, 0, LocalDate.of(2023, Month.JANUARY, 2)
            );

            assertEquals("JAKD", agreement.toolCode());
            assertEquals("DeWalt", agreement.toolBrand());
            assertEquals(ToolType.JACKHAMMER, agreement.toolType());
        }

        @Test
        @DisplayName("Should checkout Ridgid jackhammer successfully")
        void shouldCheckoutRidgidJackhammerSuccessfully() {
            RentalAgreement agreement = rentalService.checkout(
                    "JAKR", 5, 0, LocalDate.of(2023, Month.JANUARY, 2)
            );

            assertEquals("JAKR", agreement.toolCode());
            assertEquals("Ridgid", agreement.toolBrand());
            assertEquals(ToolType.JACKHAMMER, agreement.toolType());
        }
    }
}
