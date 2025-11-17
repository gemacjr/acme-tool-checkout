package model;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public record RentalAgreement(
        String toolCode,
        ToolType toolType,
        String toolBrand,
        int rentalDays,
        LocalDate checkoutDate,
        LocalDate dueDate,
        BigDecimal dailyRentalCharge,
        int chargeDays,
        BigDecimal preDiscountCharge,
        int discountPercent,
        BigDecimal discountAmount,
        BigDecimal finalCharge
) {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("MM/dd/yy");
    private static final NumberFormat CURRENCY_FORMATTER;

    static {
        CURRENCY_FORMATTER = NumberFormat.getCurrencyInstance(Locale.US);
        CURRENCY_FORMATTER.setMinimumFractionDigits(2);
        CURRENCY_FORMATTER.setMaximumFractionDigits(2);
    }

    public void print() {
        System.out.println("Tool code: " + toolCode);
        System.out.println("Tool type: " + formatToolType(toolType));
        System.out.println("Tool brand: " + toolBrand);
        System.out.println("Rental days: " + rentalDays);
        System.out.println("Checkout date: " + checkoutDate.format(DATE_FORMATTER));
        System.out.println("Due date: " + dueDate.format(DATE_FORMATTER));
        System.out.println("Daily rental charge: " + CURRENCY_FORMATTER.format(dailyRentalCharge));
        System.out.println("Charge days: " + chargeDays);
        System.out.println("Pre-discount charge: " + CURRENCY_FORMATTER.format(preDiscountCharge));
        System.out.println("Discount percent: " + discountPercent + "%");
        System.out.println("Discount amount: " + CURRENCY_FORMATTER.format(discountAmount));
        System.out.println("Final charge: " + CURRENCY_FORMATTER.format(finalCharge));
    }

    private String formatToolType(ToolType toolType) {
        String name = toolType.name();
        return name.charAt(0) + name.substring(1).toLowerCase();
    }
}
