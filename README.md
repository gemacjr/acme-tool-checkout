# ACME Tool Checkout System

A Java-based Point-of-Sale (POS) system for tool rental operations with sophisticated pricing calculations based on rental duration, holidays, and discounts.

## Features

- **Multi-mode Interface**: Demo mode, interactive checkout, and quick checkout options
- **Dynamic Pricing**: Automatic calculation based on tool type, rental period, and discounts
- **Holiday Management**: Handles Independence Day and Labor Day with weekend observation rules
- **Tool-Specific Charging**: Different charge rules for weekdays, weekends, and holidays per tool type
- **Comprehensive Validation**: Input validation with clear error messages
- **Complete Test Coverage**: 155 JUnit tests covering all business logic

## Project Structure

```
acme-tool-checkout/
├── src/
│   ├── main/java/
│   │   ├── Main.java                          # Application entry point
│   │   ├── model/
│   │   │   ├── RentalAgreement.java          # Immutable rental contract record
│   │   │   ├── Tool.java                      # Tool entity record
│   │   │   └── ToolType.java                  # Tool categories with pricing rules
│   │   ├── service/
│   │   │   ├── RentalService.java            # Core checkout and pricing logic
│   │   │   ├── HolidayService.java           # Holiday calculation service
│   │   │   └── ToolInventory.java            # Tool catalog singleton
│   │   └── exception/
│   │       ├── InvalidRentalDaysException.java
│   │       └── InvalidDiscountPercentException.java
│   └── test/java/
│       ├── model/                             # Model tests (3 classes, 60 tests)
│       ├── service/                           # Service tests (3 classes, 78 tests)
│       └── exception/                         # Exception tests (2 classes, 30 tests)
├── pom.xml
├── CLAUDE.md                                  # Development guidance for AI assistants
└── README.md
```

## Technology Stack

- **Java**: 17 (using records, switch expressions)
- **Build Tool**: Maven 3.x
- **Testing**: JUnit 5 (Jupiter)
- **Decimal Precision**: BigDecimal with HALF_UP rounding

## Installation

### Prerequisites

- Java 17 or higher
- Maven 3.x

### Clone and Build

```bash
# Navigate to the project directory
cd acme-tool-checkout

# Compile the project
mvn clean compile

# Run tests
mvn test

# Package the application
mvn package
```

## Usage

### Running the Application

**Option 1: Using Maven**
```bash
mvn exec:java -Dexec.mainClass="Main"
```

**Option 2: Using JAR**
```bash
# Build the JAR first
mvn clean package

# Run the JAR
java -jar target/acme-tool-checkout-1.0-SNAPSHOT.jar
```

### Application Modes

#### 1. Demo Mode
Runs all 6 test scenarios from the specification automatically.

```
Example output:
--- Test 2: Ladder with Independence Day Weekend ---
Tool code: LADW
Tool type: Ladder
Tool brand: Werner
Rental days: 3
Checkout date: 07/02/20
Due date: 07/05/20
Daily rental charge: $1.99
Charge days: 2
Pre-discount charge: $3.98
Discount percent: 10%
Discount amount: $0.40
Final charge: $3.58
```

#### 2. Interactive Checkout
Step-by-step guided checkout with validation.

```
Prompts for:
- Tool code (CHNS, LADW, JAKD, JAKR)
- Rental days (minimum 1)
- Discount percent (0-100)
- Checkout date (M/d/yy format)
```

#### 3. Quick Checkout
Single-line input for fast transactions.

```
Format: ToolCode RentalDays DiscountPercent Date
Example: LADW 3 10 7/2/20
```

#### 4. View Available Tools
Displays the complete tool catalog with pricing.

## Available Tools

| Tool Code | Tool Type  | Brand  | Daily Charge |
|-----------|------------|--------|--------------|
| CHNS      | Chainsaw   | Stihl  | $1.49        |
| LADW      | Ladder     | Werner | $1.99        |
| JAKD      | Jackhammer | DeWalt | $2.99        |
| JAKR      | Jackhammer | Ridgid | $2.99        |

## Tool Type Charging Rules

### Ladder
- **Daily Charge**: $1.99
- **Weekday Charge**: Yes
- **Weekend Charge**: Yes
- **Holiday Charge**: No

### Chainsaw
- **Daily Charge**: $1.49
- **Weekday Charge**: Yes
- **Weekend Charge**: No
- **Holiday Charge**: Yes

### Jackhammer
- **Daily Charge**: $2.99
- **Weekday Charge**: Yes
- **Weekend Charge**: No
- **Holiday Charge**: No

## Business Rules

### Rental Period
- Minimum rental: 1 day
- Rental period starts the day **after** checkout
- Checkout day itself is not charged

### Discount
- Must be in range 0-100%
- Applied to pre-discount charge
- Discount amount rounded to cents (HALF_UP)

### Holidays
The system recognizes two holidays:

#### Independence Day (July 4th)
- If Saturday: Observed on Friday (July 3)
- If Sunday: Observed on Monday (July 5)
- Otherwise: Observed on July 4

#### Labor Day
- First Monday in September

### Chargeable Days Calculation
The system evaluates each day in the rental period:

1. Check if day is an observed holiday → Use tool's holiday charge flag
2. Else check if day is weekend (Sat/Sun) → Use tool's weekend charge flag
3. Otherwise treat as weekday → Use tool's weekday charge flag

## Test Coverage

The project includes 155 comprehensive tests across 8 test classes:

### Service Tests (78 tests)
- **RentalServiceTest**: Core business logic, all specification scenarios, pricing
- **HolidayServiceTest**: Holiday calculations, weekend observations
- **ToolInventoryTest**: Inventory management, singleton pattern

### Model Tests (60 tests)
- **ToolTest**: Validation, record behavior, immutability
- **ToolTypeTest**: Pricing rules, enum behavior, charge flags
- **RentalAgreementTest**: Formatting, calculations, immutability

### Exception Tests (30 tests)
- **InvalidRentalDaysExceptionTest**: Validation scenarios
- **InvalidDiscountPercentExceptionTest**: Boundary conditions

### Running Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=RentalServiceTest

# Run specific test method
mvn test -Dtest=RentalServiceTest#test2LadderIndependenceDayWeekend

# Run tests with coverage (requires jacoco plugin)
mvn clean test jacoco:report
```

## Specification Test Scenarios

All 6 test scenarios from the original specification are implemented and passing:

| Test | Tool | Days | Discount | Checkout Date | Expected Charge Days | Expected Final Charge |
|------|------|------|----------|---------------|---------------------|----------------------|
| 1    | JAKR | 5    | 101%     | 9/3/15        | N/A (Exception)     | N/A                  |
| 2    | LADW | 3    | 10%      | 7/2/20        | 2                   | $3.58                |
| 3    | CHNS | 5    | 25%      | 7/2/15        | 3                   | $3.35                |
| 4    | JAKD | 6    | 0%       | 9/3/15        | 3                   | $8.97                |
| 5    | JAKR | 9    | 0%       | 7/2/15        | 5                   | $14.95               |
| 6    | JAKR | 4    | 50%      | 7/2/20        | 1                   | $1.49                |

## Examples

### Example 1: Weekend Rental with Holiday
```java
// Ladder rented over July 4th weekend 2020
// Friday 7/3 is observed Independence Day (Saturday moved to Friday)
// Rental: 7/2 (checkout) → charges 7/3, 7/4, 7/5
// 7/3: Observed holiday - NOT charged (ladder doesn't charge holidays)
// 7/4: Saturday - charged (ladder charges weekends)
// 7/5: Sunday - charged (ladder charges weekends)
Result: 2 charge days × $1.99 = $3.98
10% discount = $0.40 off
Final: $3.58
```

### Example 2: Jackhammer Weekday Only
```java
// Jackhammer rented Thursday to following Tuesday (6 days)
// Includes Labor Day Monday (9/7/15)
// Rental: 9/3 (checkout) → charges 9/4, 9/5, 9/6, 9/7, 9/8, 9/9
// 9/4: Friday - charged
// 9/5: Saturday - NOT charged (no weekend charge)
// 9/6: Sunday - NOT charged (no weekend charge)
// 9/7: Monday (Labor Day) - NOT charged (no holiday charge)
// 9/8: Tuesday - charged
// 9/9: Wednesday - charged
Result: 3 charge days × $2.99 = $8.97
```

## Error Handling

The system provides clear error messages for invalid inputs:

```
✗ Checkout Failed: Rental day count must be 1 or greater. Provided: 0
✗ Checkout Failed: Discount percent must be in the range 0-100. Provided: 101
✗ Checkout Failed: Tool code not found: INVALID
✗ Error: Invalid date format. Please use M/d/yy (e.g., 7/2/20)
```

## Code Quality

### Design Patterns
- **Singleton**: HolidayService, ToolInventory
- **Record**: Immutable data objects (Tool, RentalAgreement)
- **Enum**: ToolType with behavior
- **Strategy**: Different charging rules per tool type

### Best Practices
- Immutable domain objects
- BigDecimal for monetary calculations
- Clear separation of concerns
- Comprehensive validation
- Descriptive naming conventions
- Extensive test coverage

## Development

### Adding a New Tool
1. Add tool instance to `ToolInventory.initializeTools()`
2. Update `Main.displayAvailableTools()` with new tool details
3. Add tests in `ToolInventoryTest`

### Adding a New Holiday
1. Add holiday calculation method to `HolidayService`
2. Update `getObservedHolidays()` to include new holiday
3. Add tests in `HolidayServiceTest`

### Modifying Charging Rules
1. Update `ToolType` enum constants
2. Update corresponding tests
3. Verify all specification tests still pass

## License

This project is for demonstration purposes.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Write tests for new functionality
4. Ensure all tests pass: `mvn test`
5. Submit a pull request

## Support

For questions or issues, please refer to:
- CLAUDE.md for development guidance
- AI_INTERACTION_LOG.md for implementation history
- Test files for usage examples

## Version History

### 1.0-SNAPSHOT
- Initial release
- Complete tool rental POS system
- Interactive console interface
- Full test coverage (155 tests)
- All specification scenarios implemented
