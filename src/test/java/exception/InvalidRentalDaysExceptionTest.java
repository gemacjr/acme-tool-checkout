package exception;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("InvalidRentalDaysException Tests")
class InvalidRentalDaysExceptionTest {

    @Nested
    @DisplayName("Constructor Tests")
    class ConstructorTests {

        @Test
        @DisplayName("Should create exception with message")
        void shouldCreateExceptionWithMessage() {
            String message = "Rental day count must be 1 or greater. Provided: 0";
            InvalidRentalDaysException exception = new InvalidRentalDaysException(message);

            assertEquals(message, exception.getMessage());
        }

        @Test
        @DisplayName("Should create exception with null message")
        void shouldCreateExceptionWithNullMessage() {
            InvalidRentalDaysException exception = new InvalidRentalDaysException(null);
            assertNull(exception.getMessage());
        }

        @Test
        @DisplayName("Should create exception with empty message")
        void shouldCreateExceptionWithEmptyMessage() {
            InvalidRentalDaysException exception = new InvalidRentalDaysException("");
            assertEquals("", exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Inheritance Tests")
    class InheritanceTests {

        @Test
        @DisplayName("Should extend RuntimeException")
        void shouldExtendRuntimeException() {
            InvalidRentalDaysException exception = new InvalidRentalDaysException("Test message");
            assertTrue(exception instanceof RuntimeException);
        }

        @Test
        @DisplayName("Should be throwable")
        void shouldBeThrowable() {
            assertThrows(InvalidRentalDaysException.class, () -> {
                throw new InvalidRentalDaysException("Test exception");
            });
        }

        @Test
        @DisplayName("Should be catchable as RuntimeException")
        void shouldBeCatchableAsRuntimeException() {
            try {
                throw new InvalidRentalDaysException("Test message");
            } catch (RuntimeException e) {
                assertTrue(e instanceof InvalidRentalDaysException);
                assertEquals("Test message", e.getMessage());
            }
        }
    }

    @Nested
    @DisplayName("Exception Message Tests")
    class ExceptionMessageTests {

        @Test
        @DisplayName("Should preserve exact message for negative rental days")
        void shouldPreserveExactMessageForNegativeRentalDays() {
            String message = "Rental day count must be 1 or greater. Provided: -5";
            InvalidRentalDaysException exception = new InvalidRentalDaysException(message);

            assertEquals(message, exception.getMessage());
            assertTrue(exception.getMessage().contains("-5"));
        }

        @Test
        @DisplayName("Should preserve exact message for zero rental days")
        void shouldPreserveExactMessageForZeroRentalDays() {
            String message = "Rental day count must be 1 or greater. Provided: 0";
            InvalidRentalDaysException exception = new InvalidRentalDaysException(message);

            assertEquals(message, exception.getMessage());
            assertTrue(exception.getMessage().contains("0"));
        }

        @Test
        @DisplayName("Should preserve custom error messages")
        void shouldPreserveCustomErrorMessages() {
            String customMessage = "Custom error: Invalid rental period";
            InvalidRentalDaysException exception = new InvalidRentalDaysException(customMessage);

            assertEquals(customMessage, exception.getMessage());
        }
    }

    @Nested
    @DisplayName("Usage Scenario Tests")
    class UsageScenarioTests {

        @Test
        @DisplayName("Should be thrown and caught correctly in validation scenario")
        void shouldBeThrownAndCaughtCorrectlyInValidationScenario() {
            int rentalDays = -1;

            InvalidRentalDaysException exception = assertThrows(
                    InvalidRentalDaysException.class,
                    () -> validateRentalDays(rentalDays)
            );

            assertTrue(exception.getMessage().contains("must be 1 or greater"));
        }

        @Test
        @DisplayName("Should not be thrown when rental days is valid")
        void shouldNotBeThrownWhenRentalDaysIsValid() {
            assertDoesNotThrow(() -> validateRentalDays(1));
            assertDoesNotThrow(() -> validateRentalDays(5));
            assertDoesNotThrow(() -> validateRentalDays(100));
        }

        private void validateRentalDays(int rentalDays) {
            if (rentalDays < 1) {
                throw new InvalidRentalDaysException(
                        "Rental day count must be 1 or greater. Provided: " + rentalDays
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
            InvalidRentalDaysException exception = new InvalidRentalDaysException("Test message");
            assertNotNull(exception.getStackTrace());
            assertTrue(exception.getStackTrace().length > 0);
        }

        @Test
        @DisplayName("Should contain correct class in stack trace")
        void shouldContainCorrectClassInStackTrace() {
            InvalidRentalDaysException exception = new InvalidRentalDaysException("Test message");
            StackTraceElement[] stackTrace = exception.getStackTrace();

            boolean containsTestClass = false;
            for (StackTraceElement element : stackTrace) {
                if (element.getClassName().contains("InvalidRentalDaysExceptionTest")) {
                    containsTestClass = true;
                    break;
                }
            }
            assertTrue(containsTestClass);
        }
    }
}
