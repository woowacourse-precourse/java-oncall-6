package oncall.util;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.Locale;
import java.util.Map;

import static java.util.Map.entry;
import static oncall.util.ErrorMessage.INVALID_DAY_OF_WEEK_FORMAT_ERROR;

public class DateUtil {

    /**
     * 특정 월의 특정 요일의 첫번째 날 반환
     */
    public static int getStartDayWithDayOfWeek(int year, int month, DayOfWeek dayOfWeek) {
        for (int day = 1; day <= getLastDayOfMonth(year, month); day++) {
            DayOfWeek dow = LocalDate.of(year, month, day).getDayOfWeek();
            if (dow.equals(dayOfWeek)) {
                return day;
            }
        }
        throw new IllegalArgumentException(INVALID_DAY_OF_WEEK_FORMAT_ERROR.getMessage());
    }

    /**
     * 특정 년, 월의 마지막 날 반환
     */
    public static int getLastDayOfMonth(int year, int month) {
        return YearMonth.of(year, month).atEndOfMonth().getDayOfMonth();
    }

    /**
     * 해당 년,월,일이 주말인지 여부 반환
     */
    public static boolean isWeekend(int year, int month, int day) {
        boolean isWeekend = false;
        int value = LocalDate.of(year, month, day).getDayOfWeek().getValue();
        if (value == 6 || value == 7) { // 6: 토, 7: 일
            isWeekend = true;
        }
        return isWeekend;
    }

    private static final Map<String, DayOfWeek> DAY_OF_WEEK_MAP = Map.ofEntries(
            entry("월", DayOfWeek.MONDAY),
            entry("월요일", DayOfWeek.MONDAY),
            entry("화", DayOfWeek.TUESDAY),
            entry("화요일", DayOfWeek.TUESDAY),
            entry("수", DayOfWeek.WEDNESDAY),
            entry("수요일", DayOfWeek.WEDNESDAY),
            entry("목", DayOfWeek.THURSDAY),
            entry("목요일", DayOfWeek.THURSDAY),
            entry("금", DayOfWeek.FRIDAY),
            entry("금요일", DayOfWeek.FRIDAY),
            entry("토", DayOfWeek.SATURDAY),
            entry("토요일", DayOfWeek.SATURDAY),
            entry("일", DayOfWeek.SUNDAY),
            entry("일요일", DayOfWeek.SUNDAY)
    );

    /**
     * 문자열형태의 요일을 DayOfWeek 객체로 반환
     */
    public static DayOfWeek parseDayOfWeek(String value) {
        DayOfWeek result = DAY_OF_WEEK_MAP.get(value);
        if (result == null) {
            throw new IllegalArgumentException("잘못된 요일: " + value);
        }
        return result;
    }

}
