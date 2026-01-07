package oncall.domain;

import java.time.LocalDate;
import java.util.List;

import static oncall.util.Constant.YEAR;

public class HolidayPolicy {
    private static final List<LocalDate> HOLIDAY_LIST = List.of(
            LocalDate.of(YEAR, 1, 1),
            LocalDate.of(YEAR, 3, 1),
            LocalDate.of(YEAR, 5, 5),
            LocalDate.of(YEAR, 6, 6),
            LocalDate.of(YEAR, 8, 15),
            LocalDate.of(YEAR, 10, 3),
            LocalDate.of(YEAR, 10, 9),
            LocalDate.of(YEAR, 12, 25)
    );


    public boolean isHoliday(int year, int month, int day) {
        return HOLIDAY_LIST.contains(LocalDate.of(year, month, day));
    }


}
