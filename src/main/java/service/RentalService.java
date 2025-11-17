package service;

import exception.InvalidDiscountPercentException;
import exception.InvalidRentalDaysException;
import model.RentalAgreement;
import model.Tool;
import model.ToolType;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.DayOfWeek;
import java.time.LocalDate;


public class RentalService {
    private final ToolInventory toolInventory;
    private final HolidayService holidayService;

    public RentalService() {
        this.toolInventory = ToolInventory.getInstance();
        this.holidayService = HolidayService.getInstance();
    }

    public RentalAgreement checkout(String toolCode, int rentalDays, int discountPercent, LocalDate checkoutDate) {

        validateRentalDays(rentalDays);
        validateDiscountPercent(discountPercent);


        final Tool tool = toolInventory.getTool(toolCode)
                .orElseThrow(() -> new IllegalArgumentException("Tool code not found: " + toolCode));

        final LocalDate dueDate = checkoutDate.plusDays(rentalDays);

        final int chargeDays = calculateChargeDays(tool.toolType(), checkoutDate, rentalDays);

        final BigDecimal dailyCharge = tool.toolType().getDailyCharge();
        final BigDecimal preDiscountCharge = dailyCharge.multiply(BigDecimal.valueOf(chargeDays))
                .setScale(2, RoundingMode.HALF_UP);

        final BigDecimal discountAmount = preDiscountCharge
                .multiply(BigDecimal.valueOf(discountPercent))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        final BigDecimal finalCharge = preDiscountCharge.subtract(discountAmount);

        return new RentalAgreement(
                tool.toolCode(),
                tool.toolType(),
                tool.brand(),
                rentalDays,
                checkoutDate,
                dueDate,
                dailyCharge,
                chargeDays,
                preDiscountCharge,
                discountPercent,
                discountAmount,
                finalCharge
        );
    }

    private void validateRentalDays(int rentalDays) {
        if (rentalDays < 1) {
            throw new InvalidRentalDaysException("Rental day count must be 1 or greater. Provided: " + rentalDays);
        }
    }

    private void validateDiscountPercent(int discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new InvalidDiscountPercentException("Discount percent must be in the range 0-100. Provided: " + discountPercent);
        }
    }

    private int calculateChargeDays(ToolType toolType, LocalDate checkoutDate, int rentalDays) {
        int chargeDays = 0;
        LocalDate currentDate = checkoutDate.plusDays(1); // Start from day after checkout
        final LocalDate dueDate = checkoutDate.plusDays(rentalDays);

        while (!currentDate.isAfter(dueDate)) {
            if (isChargeableDay(toolType, currentDate)) {
                chargeDays++;
            }
            currentDate = currentDate.plusDays(1);
        }

        return chargeDays;
    }

    private boolean isChargeableDay(ToolType toolType, LocalDate date) {
        final boolean isWeekend = isWeekend(date);
        final boolean isHoliday = holidayService.isObservedHoliday(date);


        if (isHoliday) {
            return toolType.isHolidayCharge();
        }

        if (isWeekend) {
            return toolType.isWeekendCharge();
        }

        return toolType.isWeekdayCharge();
    }

    private boolean isWeekend(LocalDate date) {
        final DayOfWeek dayOfWeek = date.getDayOfWeek();
        return dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
    }
}

