# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Java-based Tool Rental Point-of-Sale (POS) system that manages tool rentals with pricing calculations based on rental duration, holidays, and discounts. The system handles specialized charging rules for different tool types (weekday/weekend/holiday charging).

## Build and Development Commands

### Build
```bash
mvn clean compile
```

### Run Application
```bash
mvn exec:java -Dexec.mainClass="Main"
```

### Run Tests
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn test -Dtest=ClassName
```

### Run Specific Test Method
```bash
mvn test -Dtest=ClassName#methodName
```

### Package
```bash
mvn package
```

## Architecture

### Core Business Logic Flow

1. **RentalService** (`service/RentalService.java`) - Central orchestrator for checkout operations
   - Validates rental parameters (days >= 1, discount 0-100%)
   - Calculates chargeable days by iterating through rental period
   - Determines if each day is chargeable based on ToolType rules and HolidayService
   - Computes pricing: pre-discount charge, discount amount, final charge
   - Returns immutable RentalAgreement record

2. **Chargeable Day Logic** - Key algorithm in `RentalService.calculateChargeDays()`
   - Starts counting from day AFTER checkout date
   - For each day, checks holiday status first, then weekend, then defaults to weekday
   - Uses ToolType's charge flags (weekday/weekend/holiday) to determine if day counts
   - Different tool types have different charging patterns (see ToolType enum)

3. **Holiday Handling** (`service/HolidayService.java`)
   - Independence Day (July 4): Observed on Friday if Saturday, Monday if Sunday
   - Labor Day: First Monday in September
   - Uses singleton pattern for shared holiday calculation

4. **Tool Inventory** (`service/ToolInventory.java`)
   - Singleton managing available tools
   - Hard-coded inventory: CHNS (Chainsaw/Stihl), LADW (Ladder/Werner), JAKD (Jackhammer/DeWalt), JAKR (Jackhammer/Ridgid)

### Data Model

- **Tool** (`model/Tool.java`) - Record with toolCode, ToolType, brand
- **ToolType** (`model/ToolType.java`) - Enum defining LADDER, CHAINSAW, JACKHAMMER
  - Each has: dailyCharge (BigDecimal), weekdayCharge, weekendCharge, holidayCharge flags
  - LADDER: charges on weekdays and weekends, not holidays
  - CHAINSAW: charges on weekdays and holidays, not weekends
  - JACKHAMMER: charges only on weekdays
- **RentalAgreement** (`model/RentalAgreement.java`) - Immutable record containing all rental details and calculations

### Exception Handling

Custom exceptions in `exception/` package:
- `InvalidRentalDaysException` - Thrown when rental days < 1
- `InvalidDiscountPercentException` - Thrown when discount not in range 0-100

## Important Implementation Details

- All monetary calculations use `BigDecimal` with `RoundingMode.HALF_UP` to 2 decimal places
- Date calculations use `java.time.LocalDate` - no time zones involved
- Rental period starts the day AFTER checkout (checkout day itself is not charged)
- Holiday checking has priority over weekend checking in chargeable day logic
- Services use singleton pattern (HolidayService, ToolInventory)

## Java Version

Project uses Java 17 with features like records and switch expressions.
