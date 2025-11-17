package model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tool Tests")
class ToolTest {

    @Nested
    @DisplayName("Constructor Validation Tests")
    class ConstructorValidationTests {

        @Test
        @DisplayName("Should create valid tool with all parameters")
        void shouldCreateValidTool() {
            Tool tool = new Tool("TEST", ToolType.LADDER, "TestBrand");

            assertEquals("TEST", tool.toolCode());
            assertEquals(ToolType.LADDER, tool.toolType());
            assertEquals("TestBrand", tool.brand());
        }

        @Test
        @DisplayName("Should throw exception when tool code is null")
        void shouldThrowExceptionWhenToolCodeIsNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool(null, ToolType.LADDER, "TestBrand")
            );
            assertTrue(exception.getMessage().contains("Tool code cannot be null or empty"));
        }

        @Test
        @DisplayName("Should throw exception when tool code is empty")
        void shouldThrowExceptionWhenToolCodeIsEmpty() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("", ToolType.LADDER, "TestBrand")
            );
            assertTrue(exception.getMessage().contains("Tool code cannot be null or empty"));
        }

        @Test
        @DisplayName("Should throw exception when tool code is blank")
        void shouldThrowExceptionWhenToolCodeIsBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("   ", ToolType.LADDER, "TestBrand")
            );
            assertTrue(exception.getMessage().contains("Tool code cannot be null or empty"));
        }

        @Test
        @DisplayName("Should throw exception when tool type is null")
        void shouldThrowExceptionWhenToolTypeIsNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("TEST", null, "TestBrand")
            );
            assertTrue(exception.getMessage().contains("Tool type cannot be null"));
        }

        @Test
        @DisplayName("Should throw exception when brand is null")
        void shouldThrowExceptionWhenBrandIsNull() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("TEST", ToolType.LADDER, null)
            );
            assertTrue(exception.getMessage().contains("Brand cannot be null or empty"));
        }

        @Test
        @DisplayName("Should throw exception when brand is empty")
        void shouldThrowExceptionWhenBrandIsEmpty() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("TEST", ToolType.LADDER, "")
            );
            assertTrue(exception.getMessage().contains("Brand cannot be null or empty"));
        }

        @Test
        @DisplayName("Should throw exception when brand is blank")
        void shouldThrowExceptionWhenBrandIsBlank() {
            IllegalArgumentException exception = assertThrows(
                    IllegalArgumentException.class,
                    () -> new Tool("TEST", ToolType.LADDER, "   ")
            );
            assertTrue(exception.getMessage().contains("Brand cannot be null or empty"));
        }
    }

    @Nested
    @DisplayName("Record Behavior Tests")
    class RecordBehaviorTests {

        @Test
        @DisplayName("Should be equal when all fields are equal")
        void shouldBeEqualWhenAllFieldsAreEqual() {
            Tool tool1 = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");
            Tool tool2 = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");

            assertEquals(tool1, tool2);
            assertEquals(tool1.hashCode(), tool2.hashCode());
        }

        @Test
        @DisplayName("Should not be equal when tool codes differ")
        void shouldNotBeEqualWhenToolCodesDiffer() {
            Tool tool1 = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");
            Tool tool2 = new Tool("LADW", ToolType.CHAINSAW, "Stihl");

            assertNotEquals(tool1, tool2);
        }

        @Test
        @DisplayName("Should not be equal when tool types differ")
        void shouldNotBeEqualWhenToolTypesDiffer() {
            Tool tool1 = new Tool("TEST", ToolType.CHAINSAW, "Brand");
            Tool tool2 = new Tool("TEST", ToolType.LADDER, "Brand");

            assertNotEquals(tool1, tool2);
        }

        @Test
        @DisplayName("Should not be equal when brands differ")
        void shouldNotBeEqualWhenBrandsDiffer() {
            Tool tool1 = new Tool("TEST", ToolType.CHAINSAW, "Brand1");
            Tool tool2 = new Tool("TEST", ToolType.CHAINSAW, "Brand2");

            assertNotEquals(tool1, tool2);
        }

        @Test
        @DisplayName("Should have working toString method")
        void shouldHaveWorkingToStringMethod() {
            Tool tool = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");
            String toString = tool.toString();

            assertNotNull(toString);
            assertTrue(toString.contains("CHNS"));
            assertTrue(toString.contains("CHAINSAW"));
            assertTrue(toString.contains("Stihl"));
        }
    }

    @Nested
    @DisplayName("Real Tool Instances Tests")
    class RealToolInstancesTests {

        @Test
        @DisplayName("Should create chainsaw tool correctly")
        void shouldCreateChainsawTool() {
            Tool chainsaw = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");

            assertEquals("CHNS", chainsaw.toolCode());
            assertEquals(ToolType.CHAINSAW, chainsaw.toolType());
            assertEquals("Stihl", chainsaw.brand());
        }

        @Test
        @DisplayName("Should create ladder tool correctly")
        void shouldCreateLadderTool() {
            Tool ladder = new Tool("LADW", ToolType.LADDER, "Werner");

            assertEquals("LADW", ladder.toolCode());
            assertEquals(ToolType.LADDER, ladder.toolType());
            assertEquals("Werner", ladder.brand());
        }

        @Test
        @DisplayName("Should create DeWalt jackhammer correctly")
        void shouldCreateDeWaltJackhammer() {
            Tool jackhammer = new Tool("JAKD", ToolType.JACKHAMMER, "DeWalt");

            assertEquals("JAKD", jackhammer.toolCode());
            assertEquals(ToolType.JACKHAMMER, jackhammer.toolType());
            assertEquals("DeWalt", jackhammer.brand());
        }

        @Test
        @DisplayName("Should create Ridgid jackhammer correctly")
        void shouldCreateRidgidJackhammer() {
            Tool jackhammer = new Tool("JAKR", ToolType.JACKHAMMER, "Ridgid");

            assertEquals("JAKR", jackhammer.toolCode());
            assertEquals(ToolType.JACKHAMMER, jackhammer.toolType());
            assertEquals("Ridgid", jackhammer.brand());
        }

        @Test
        @DisplayName("Should differentiate between two jackhammers")
        void shouldDifferentiateBetweenTwoJackhammers() {
            Tool jakd = new Tool("JAKD", ToolType.JACKHAMMER, "DeWalt");
            Tool jakr = new Tool("JAKR", ToolType.JACKHAMMER, "Ridgid");

            assertNotEquals(jakd, jakr);
            assertEquals(ToolType.JACKHAMMER, jakd.toolType());
            assertEquals(ToolType.JACKHAMMER, jakr.toolType());
            assertNotEquals(jakd.toolCode(), jakr.toolCode());
            assertNotEquals(jakd.brand(), jakr.brand());
        }
    }

    @Nested
    @DisplayName("Immutability Tests")
    class ImmutabilityTests {

        @Test
        @DisplayName("Should be immutable - cannot change after creation")
        void shouldBeImmutable() {
            Tool tool = new Tool("CHNS", ToolType.CHAINSAW, "Stihl");

            // Verify original values
            assertEquals("CHNS", tool.toolCode());
            assertEquals(ToolType.CHAINSAW, tool.toolType());
            assertEquals("Stihl", tool.brand());

            // Records are immutable - accessing fields multiple times should give same result
            assertEquals("CHNS", tool.toolCode());
            assertEquals(ToolType.CHAINSAW, tool.toolType());
            assertEquals("Stihl", tool.brand());
        }
    }
}
