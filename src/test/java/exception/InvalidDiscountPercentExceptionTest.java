package exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InvalidDiscountPercentException Tests")
class InvalidDiscountPercentExceptionTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create exception with message")
        void shouldCreateExceptionWithMessage() {
            String message = "Discount percent must be in the range 0-100. Provided: 101";
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException(message);

            assertEquals(message, exception.getMessage());
        }

        @Test
        @DisplayName("Should create exception with null message")
        void shouldCreateExceptionWithNullMessage() {
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException(null);
            assertNull(exception.getMessage());
        }

        @Test
        @DisplayName("Should create exception with empty message")
        void shouldCreateExceptionWithEmptyMessage() {
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException("");
            assertEquals("", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Inheritance Tests")
    class InheritanceTests {

        @Test
        @DisplayName("Should extend RuntimeException")
        void shouldExtendRuntimeException() {
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException("Test message");
            assertTrue(exception instanceof RuntimeException);
        }

        @Test
        @DisplayName("Should be throwable")
        void shouldBeThrowable() {
            assertThrows(InvalidDiscountPercentException.class, () -> {
                throw new InvalidDiscountPercentException("Test exception");
            });
        }

        @Test
        @DisplayName("Should be catchable as RuntimeException")
        void shouldBeCatchableAsRuntimeException() {
            try {
                throw new InvalidDiscountPercentException("Test message");
            } catch (RuntimeException e) {
                assertTrue(e instanceof InvalidDiscountPercentException);
                assertEquals("Test message", e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Exception Message Tests")
    class ExceptionMessageTests {

        @Test
        @DisplayName("Should preserve exact message for discount over 100")
        void shouldPreserveExactMessageForDiscountOver100() {
            String message = "Discount percent must be in the range 0-100. Provided: 101";
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException(message);

            assertEquals(message, exception.getMessage());
            assertTrue(exception.getMessage().contains("101"));
        }

        @Test
        @DisplayName("Should preserve exact message for negative discount")
        void shouldPreserveExactMessageForNegativeDiscount() {
            String message = "Discount percent must be in the range 0-100. Provided: -1";
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException(message);

            assertEquals(message, exception.getMessage());
            assertTrue(exception.getMessage().contains("-1"));
        }

        @Test
        @DisplayName("Should preserve custom error messages")
        void shouldPreserveCustomErrorMessages() {
            String customMessage = "Custom error: Invalid discount percentage";
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException(customMessage);

            assertEquals(customMessage, exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Usage Scenario Tests")
    class UsageScenarioTests {

        @Test
        @DisplayName("Should be thrown for discount over 100")
        void shouldBeThrownForDiscountOver100() {
            int discount = 101;

            InvalidDiscountPercentException exception = assertThrows(
                    InvalidDiscountPercentException.class,
                    () -> validateDiscountPercent(discount)
            );

            assertTrue(exception.getMessage().contains("0-100"));
            assertTrue(exception.getMessage().contains("101"));
        }

        @Test
        @DisplayName("Should be thrown for negative discount")
        void shouldBeThrownForNegativeDiscount() {
            int discount = -5;

            InvalidDiscountPercentException exception = assertThrows(
                    InvalidDiscountPercentException.class,
                    () -> validateDiscountPercent(discount)
            );

            assertTrue(exception.getMessage().contains("0-100"));
        }

        @Test
        @DisplayName("Should not be thrown for valid discount values")
        void shouldNotBeThrownForValidDiscountValues() {
            assertDoesNotThrow(() -> validateDiscountPercent(0));
            assertDoesNotThrow(() -> validateDiscountPercent(50));
            assertDoesNotThrow(() -> validateDiscountPercent(100));
        }

        @Test
        @DisplayName("Should not be thrown for boundary values 0 and 100")
        void shouldNotBeThrownForBoundaryValues() {
            assertDoesNotThrow(() -> validateDiscountPercent(0));
            assertDoesNotThrow(() -> validateDiscountPercent(100));
        }

        private void validateDiscountPercent(int discountPercent) {
            if (discountPercent < 0 || discountPercent > 100) {
                throw new InvalidDiscountPercentException(
                        "Discount percent must be in the range 0-100. Provided: " + discountPercent
                );
            }
        }
    }

    @Nested
    @DisplayName("Stack Trace Tests")
    class StackTraceTests {

        @Test
        @DisplayName("Should have stack trace")
        void shouldHaveStackTrace() {
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException("Test message");
            assertNotNull(exception.getStackTrace());
            assertTrue(exception.getStackTrace().length > 0);
        }

        @Test
        @DisplayName("Should contain correct class in stack trace")
        void shouldContainCorrectClassInStackTrace() {
            InvalidDiscountPercentException exception = new InvalidDiscountPercentException("Test message");
            StackTraceElement[] stackTrace = exception.getStackTrace();

            boolean containsTestClass = false;
            for (StackTraceElement element : stackTrace) {
                if (element.getClassName().contains("InvalidDiscountPercentExceptionTest")) {
                    containsTestClass = true;
                    break;
                }
            }
            assertTrue(containsTestClass);
        }
    }

    @Nested
    @DisplayName("Comparison with InvalidRentalDaysException Tests")
    class ComparisonTests {

        @Test
        @DisplayName("Should be different exception type from InvalidRentalDaysException")
        void shouldBeDifferentExceptionType() {
            InvalidDiscountPercentException discountException = new InvalidDiscountPercentException("Discount error");
            InvalidRentalDaysException rentalException = new InvalidRentalDaysException("Rental error");

            assertNotEquals(discountException.getClass(), rentalException.getClass());
        }

        @Test
        @DisplayName("Should not be catchable as InvalidRentalDaysException")
        void shouldNotBeCatchableAsInvalidRentalDaysException() {
            boolean caught = false;
            try {
                throw new InvalidDiscountPercentException("Test");
            } catch (InvalidRentalDaysException e) {
                caught = true;
            } catch (InvalidDiscountPercentException e) {
                // Expected path
            }
            assertFalse(caught);
        }
    }
}
