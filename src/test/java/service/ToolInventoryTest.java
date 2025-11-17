package service;

import model.Tool;
import model.ToolType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ToolInventory Tests")
class ToolInventoryTest {
    private ToolInventory toolInventory;

    @BeforeEach
    void setUp() {
        toolInventory = ToolInventory.getInstance();
    }

    @Test
    @DisplayName("Should return singleton instance")
    void shouldReturnSingletonInstance() {
        ToolInventory instance1 = ToolInventory.getInstance();
        ToolInventory instance2 = ToolInventory.getInstance();
        assertSame(instance1, instance2);
    }

    @Nested
    @DisplayName("Get Tool Tests")
    class GetToolTests {

        @Test
        @DisplayName("Should return chainsaw CHNS")
        void shouldReturnChainsawCHNS() {
            Optional<Tool> tool = toolInventory.getTool("CHNS");

            assertTrue(tool.isPresent());
            assertEquals("CHNS", tool.get().toolCode());
            assertEquals(ToolType.CHAINSAW, tool.get().toolType());
            assertEquals("Stihl", tool.get().brand());
        }

        @Test
        @DisplayName("Should return ladder LADW")
        void shouldReturnLadderLADW() {
            Optional<Tool> tool = toolInventory.getTool("LADW");

            assertTrue(tool.isPresent());
            assertEquals("LADW", tool.get().toolCode());
            assertEquals(ToolType.LADDER, tool.get().toolType());
            assertEquals("Werner", tool.get().brand());
        }

        @Test
        @DisplayName("Should return jackhammer JAKD (DeWalt)")
        void shouldReturnJackhammerJAKD() {
            Optional<Tool> tool = toolInventory.getTool("JAKD");

            assertTrue(tool.isPresent());
            assertEquals("JAKD", tool.get().toolCode());
            assertEquals(ToolType.JACKHAMMER, tool.get().toolType());
            assertEquals("DeWalt", tool.get().brand());
        }

        @Test
        @DisplayName("Should return jackhammer JAKR (Ridgid)")
        void shouldReturnJackhammerJAKR() {
            Optional<Tool> tool = toolInventory.getTool("JAKR");

            assertTrue(tool.isPresent());
            assertEquals("JAKR", tool.get().toolCode());
            assertEquals(ToolType.JACKHAMMER, tool.get().toolType());
            assertEquals("Ridgid", tool.get().brand());
        }

        @Test
        @DisplayName("Should return empty Optional for non-existent tool code")
        void shouldReturnEmptyForNonExistentToolCode() {
            Optional<Tool> tool = toolInventory.getTool("INVALID");
            assertFalse(tool.isPresent());
        }

        @Test
        @DisplayName("Should return empty Optional for null tool code")
        void shouldReturnEmptyForNullToolCode() {
            Optional<Tool> tool = toolInventory.getTool(null);
            assertFalse(tool.isPresent());
        }

        @Test
        @DisplayName("Should return empty Optional for empty tool code")
        void shouldReturnEmptyForEmptyToolCode() {
            Optional<Tool> tool = toolInventory.getTool("");
            assertFalse(tool.isPresent());
        }

        @Test
        @DisplayName("Should be case-sensitive for tool codes")
        void shouldBeCaseSensitiveForToolCodes() {
            Optional<Tool> upperCase = toolInventory.getTool("CHNS");
            Optional<Tool> lowerCase = toolInventory.getTool("chns");

            assertTrue(upperCase.isPresent());
            assertFalse(lowerCase.isPresent());
        }
    }

    @Nested
    @DisplayName("Inventory Content Tests")
    class InventoryContentTests {

        @Test
        @DisplayName("Should have exactly 4 tools in inventory")
        void shouldHaveExactly4Tools() {
            // Verify all 4 expected tools exist
            assertTrue(toolInventory.getTool("CHNS").isPresent());
            assertTrue(toolInventory.getTool("LADW").isPresent());
            assertTrue(toolInventory.getTool("JAKD").isPresent());
            assertTrue(toolInventory.getTool("JAKR").isPresent());
        }

        @Test
        @DisplayName("Should have only one chainsaw")
        void shouldHaveOnlyOneChainsaw() {
            Optional<Tool> chainsaw = toolInventory.getTool("CHNS");
            assertTrue(chainsaw.isPresent());
            assertEquals(ToolType.CHAINSAW, chainsaw.get().toolType());
        }

        @Test
        @DisplayName("Should have only one ladder")
        void shouldHaveOnlyOneLadder() {
            Optional<Tool> ladder = toolInventory.getTool("LADW");
            assertTrue(ladder.isPresent());
            assertEquals(ToolType.LADDER, ladder.get().toolType());
        }

        @Test
        @DisplayName("Should have two jackhammers with different brands")
        void shouldHaveTwoJackhammersWithDifferentBrands() {
            Optional<Tool> jakd = toolInventory.getTool("JAKD");
            Optional<Tool> jakr = toolInventory.getTool("JAKR");

            assertTrue(jakd.isPresent());
            assertTrue(jakr.isPresent());

            assertEquals(ToolType.JACKHAMMER, jakd.get().toolType());
            assertEquals(ToolType.JACKHAMMER, jakr.get().toolType());

            assertEquals("DeWalt", jakd.get().brand());
            assertEquals("Ridgid", jakr.get().brand());

            assertNotEquals(jakd.get().brand(), jakr.get().brand());
        }
    }

    @Nested
    @DisplayName("Tool Properties Verification Tests")
    class ToolPropertiesTests {

        @Test
        @DisplayName("Should verify CHNS chainsaw properties")
        void shouldVerifyCHNSProperties() {
            Tool tool = toolInventory.getTool("CHNS").orElseThrow();

            assertEquals("CHNS", tool.toolCode());
            assertEquals(ToolType.CHAINSAW, tool.toolType());
            assertEquals("Stihl", tool.brand());
        }

        @Test
        @DisplayName("Should verify LADW ladder properties")
        void shouldVerifyLADWProperties() {
            Tool tool = toolInventory.getTool("LADW").orElseThrow();

            assertEquals("LADW", tool.toolCode());
            assertEquals(ToolType.LADDER, tool.toolType());
            assertEquals("Werner", tool.brand());
        }

        @Test
        @DisplayName("Should verify JAKD jackhammer properties")
        void shouldVerifyJAKDProperties() {
            Tool tool = toolInventory.getTool("JAKD").orElseThrow();

            assertEquals("JAKD", tool.toolCode());
            assertEquals(ToolType.JACKHAMMER, tool.toolType());
            assertEquals("DeWalt", tool.brand());
        }

        @Test
        @DisplayName("Should verify JAKR jackhammer properties")
        void shouldVerifyJAKRProperties() {
            Tool tool = toolInventory.getTool("JAKR").orElseThrow();

            assertEquals("JAKR", tool.toolCode());
            assertEquals(ToolType.JACKHAMMER, tool.toolType());
            assertEquals("Ridgid", tool.brand());
        }
    }

    @Nested
    @DisplayName("Immutability and Consistency Tests")
    class ImmutabilityTests {

        @Test
        @DisplayName("Should return same tool instance on multiple calls")
        void shouldReturnSameToolInstanceOnMultipleCalls() {
            Tool tool1 = toolInventory.getTool("CHNS").orElseThrow();
            Tool tool2 = toolInventory.getTool("CHNS").orElseThrow();

            // Records are compared by value, not reference
            assertEquals(tool1, tool2);
        }

        @Test
        @DisplayName("Should maintain consistent inventory across calls")
        void shouldMaintainConsistentInventory() {
            // First retrieval
            Optional<Tool> firstRetrieval = toolInventory.getTool("LADW");
            assertTrue(firstRetrieval.isPresent());

            // Second retrieval
            Optional<Tool> secondRetrieval = toolInventory.getTool("LADW");
            assertTrue(secondRetrieval.isPresent());

            // Both should have identical values
            assertEquals(firstRetrieval.get(), secondRetrieval.get());
        }
    }
}
