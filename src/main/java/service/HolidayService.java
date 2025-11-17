package service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.temporal.TemporalAdjusters;
import java.util.HashSet;
import java.util.Set;

public class HolidayService {
    private static final HolidayService INSTANCE = new HolidayService();

    private HolidayService() {
    }

    public static HolidayService getInstance() {
        return INSTANCE;
    }

    public boolean isObservedHoliday(LocalDate date) {
        return getObservedHolidays(date.getYear()).contains(date);
    }

    public Set<LocalDate> getObservedHolidays(int year) {
        final Set<LocalDate> holidays = new HashSet<>();
        holidays.add(getObservedIndependenceDay(year));
        holidays.add(getLaborDay(year));
        return holidays;
    }

    private LocalDate getObservedIndependenceDay(int year) {
        final LocalDate independenceDay = LocalDate.of(year, Month.JULY, 4);
        final DayOfWeek dayOfWeek = independenceDay.getDayOfWeek();

        return switch (dayOfWeek) {
            case SATURDAY -> independenceDay.minusDays(1); // Friday
            case SUNDAY -> independenceDay.plusDays(1);    // Monday
            default -> independenceDay;
        };
    }

    private LocalDate getLaborDay(int year) {
        return LocalDate.of(year, Month.SEPTEMBER, 1)
                .with(TemporalAdjusters.firstInMonth(DayOfWeek.MONDAY));
    }
}

