package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("RentalAgreement Tests")
class RentalAgreementTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create rental agreement with all fields")
        void shouldCreateRentalAgreementWithAllFields() {
            RentalAgreement agreement = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.95")
            );

            assertEquals("LADW", agreement.toolCode());
            assertEquals(ToolType.LADDER, agreement.toolType());
            assertEquals("Werner", agreement.toolBrand());
            assertEquals(5, agreement.rentalDays());
            assertEquals(LocalDate.of(2023, Month.JULY, 2), agreement.checkoutDate());
            assertEquals(LocalDate.of(2023, Month.JULY, 7), agreement.dueDate());
            assertEquals(new BigDecimal("1.99"), agreement.dailyRentalCharge());
            assertEquals(5, agreement.chargeDays());
            assertEquals(new BigDecimal("9.95"), agreement.preDiscountCharge());
            assertEquals(10, agreement.discountPercent());
            assertEquals(new BigDecimal("1.00"), agreement.discountAmount());
            assertEquals(new BigDecimal("8.95"), agreement.finalCharge());
        }

        @Test
        @DisplayName("Should create rental agreement with no discount")
        void shouldCreateRentalAgreementWithNoDiscount() {
            RentalAgreement agreement = new RentalAgreement(
                    "CHNS",
                    ToolType.CHAINSAW,
                    "Stihl",
                    3,
                    LocalDate.of(2023, Month.JANUARY, 2),
                    LocalDate.of(2023, Month.JANUARY, 5),
                    new BigDecimal("1.49"),
                    3,
                    new BigDecimal("4.47"),
                    0,
                    new BigDecimal("0.00"),
                    new BigDecimal("4.47")
            );

            assertEquals(0, agreement.discountPercent());
            assertEquals(new BigDecimal("0.00"), agreement.discountAmount());
            assertEquals(agreement.preDiscountCharge(), agreement.finalCharge());
        }

        @Test
        @DisplayName("Should create rental agreement with 100% discount")
        void shouldCreateRentalAgreementWith100PercentDiscount() {
            RentalAgreement agreement = new RentalAgreement(
                    "JAKR",
                    ToolType.JACKHAMMER,
                    "Ridgid",
                    5,
                    LocalDate.of(2023, Month.JANUARY, 2),
                    LocalDate.of(2023, Month.JANUARY, 7),
                    new BigDecimal("2.99"),
                    5,
                    new BigDecimal("14.95"),
                    100,
                    new BigDecimal("14.95"),
                    new BigDecimal("0.00")
            );

            assertEquals(100, agreement.discountPercent());
            assertEquals(agreement.preDiscountCharge(), agreement.discountAmount());
            assertEquals(new BigDecimal("0.00"), agreement.finalCharge());
        }
    }

    @Nested
    @DisplayName("Print Method Tests")
    class PrintMethodTests {

        @Test
        @DisplayName("Should print all rental agreement fields")
        void shouldPrintAllRentalAgreementFields() {
            RentalAgreement agreement = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    3,
                    LocalDate.of(2020, Month.JULY, 2),
                    LocalDate.of(2020, Month.JULY, 5),
                    new BigDecimal("1.99"),
                    2,
                    new BigDecimal("3.98"),
                    10,
                    new BigDecimal("0.40"),
                    new BigDecimal("3.58")
            );

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(outputStream);
            PrintStream originalOut = System.out;

            try {
                System.setOut(printStream);
                agreement.print();
                String output = outputStream.toString();

                assertTrue(output.contains("Tool code: LADW"));
                assertTrue(output.contains("Tool type: Ladder"));
                assertTrue(output.contains("Tool brand: Werner"));
                assertTrue(output.contains("Rental days: 3"));
                assertTrue(output.contains("Checkout date: 07/02/20"));
                assertTrue(output.contains("Due date: 07/05/20"));
                assertTrue(output.contains("Daily rental charge: $1.99"));
                assertTrue(output.contains("Charge days: 2"));
                assertTrue(output.contains("Pre-discount charge: $3.98"));
                assertTrue(output.contains("Discount percent: 10%"));
                assertTrue(output.contains("Discount amount: $0.40"));
                assertTrue(output.contains("Final charge: $3.58"));
            } finally {
                System.setOut(originalOut);
            }
        }

        @Test
        @DisplayName("Should format tool type with proper capitalization")
        void shouldFormatToolTypeWithProperCapitalization() {
            RentalAgreement agreement = new RentalAgreement(
                    "JAKR",
                    ToolType.JACKHAMMER,
                    "Ridgid",
                    1,
                    LocalDate.of(2020, Month.JULY, 2),
                    LocalDate.of(2020, Month.JULY, 3),
                    new BigDecimal("2.99"),
                    1,
                    new BigDecimal("2.99"),
                    0,
                    new BigDecimal("0.00"),
                    new BigDecimal("2.99")
            );

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(outputStream);
            PrintStream originalOut = System.out;

            try {
                System.setOut(printStream);
                agreement.print();
                String output = outputStream.toString();

                assertTrue(output.contains("Tool type: Jackhammer"));
                assertFalse(output.contains("Tool type: JACKHAMMER"));
            } finally {
                System.setOut(originalOut);
            }
        }

        @Test
        @DisplayName("Should format dates in MM/dd/yy format")
        void shouldFormatDatesCorrectly() {
            RentalAgreement agreement = new RentalAgreement(
                    "CHNS",
                    ToolType.CHAINSAW,
                    "Stihl",
                    5,
                    LocalDate.of(2015, Month.JULY, 2),
                    LocalDate.of(2015, Month.JULY, 7),
                    new BigDecimal("1.49"),
                    3,
                    new BigDecimal("4.47"),
                    25,
                    new BigDecimal("1.12"),
                    new BigDecimal("3.35")
            );

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(outputStream);
            PrintStream originalOut = System.out;

            try {
                System.setOut(printStream);
                agreement.print();
                String output = outputStream.toString();

                assertTrue(output.contains("07/02/15"));
                assertTrue(output.contains("07/07/15"));
            } finally {
                System.setOut(originalOut);
            }
        }

        @Test
        @DisplayName("Should format currency with dollar sign and 2 decimals")
        void shouldFormatCurrencyCorrectly() {
            RentalAgreement agreement = new RentalAgreement(
                    "JAKD",
                    ToolType.JACKHAMMER,
                    "DeWalt",
                    6,
                    LocalDate.of(2015, Month.SEPTEMBER, 3),
                    LocalDate.of(2015, Month.SEPTEMBER, 9),
                    new BigDecimal("2.99"),
                    3,
                    new BigDecimal("8.97"),
                    0,
                    new BigDecimal("0.00"),
                    new BigDecimal("8.97")
            );

            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            PrintStream printStream = new PrintStream(outputStream);
            PrintStream originalOut = System.out;

            try {
                System.setOut(printStream);
                agreement.print();
                String output = outputStream.toString();

                assertTrue(output.contains("$2.99"));
                assertTrue(output.contains("$8.97"));
                assertTrue(output.contains("$0.00"));
            } finally {
                System.setOut(originalOut);
            }
        }
    }

    @Nested
    @DisplayName("Record Behavior Tests")
    class RecordBehaviorTests {

        @Test
        @DisplayName("Should be equal when all fields match")
        void shouldBeEqualWhenAllFieldsMatch() {
            RentalAgreement agreement1 = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.95")
            );

            RentalAgreement agreement2 = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.95")
            );

            assertEquals(agreement1, agreement2);
            assertEquals(agreement1.hashCode(), agreement2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when final charges differ")
        void shouldNotBeEqualWhenFinalChargesDiffer() {
            RentalAgreement agreement1 = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.95")
            );

            RentalAgreement agreement2 = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.96") // Different final charge
            );

            assertNotEquals(agreement1, agreement2);
        }

        @Test
        @DisplayName("Should have working toString method")
        void shouldHaveWorkingToStringMethod() {
            RentalAgreement agreement = new RentalAgreement(
                    "CHNS",
                    ToolType.CHAINSAW,
                    "Stihl",
                    3,
                    LocalDate.of(2023, Month.JANUARY, 2),
                    LocalDate.of(2023, Month.JANUARY, 5),
                    new BigDecimal("1.49"),
                    3,
                    new BigDecimal("4.47"),
                    0,
                    new BigDecimal("0.00"),
                    new BigDecimal("4.47")
            );

            String toString = agreement.toString();
            assertNotNull(toString);
            assertTrue(toString.contains("CHNS"));
            assertTrue(toString.contains("Stihl"));
        }
    }

    @Nested
    @DisplayName("Immutability Tests")
    class ImmutabilityTests {

        @Test
        @DisplayName("Should be immutable - fields cannot change")
        void shouldBeImmutable() {
            RentalAgreement agreement = new RentalAgreement(
                    "LADW",
                    ToolType.LADDER,
                    "Werner",
                    5,
                    LocalDate.of(2023, Month.JULY, 2),
                    LocalDate.of(2023, Month.JULY, 7),
                    new BigDecimal("1.99"),
                    5,
                    new BigDecimal("9.95"),
                    10,
                    new BigDecimal("1.00"),
                    new BigDecimal("8.95")
            );

            // Verify values remain constant
            assertEquals("LADW", agreement.toolCode());
            assertEquals(5, agreement.rentalDays());
            assertEquals(new BigDecimal("8.95"), agreement.finalCharge());

            // Accessing multiple times should give same results
            assertEquals("LADW", agreement.toolCode());
            assertEquals(5, agreement.rentalDays());
            assertEquals(new BigDecimal("8.95"), agreement.finalCharge());
        }
    }
}
