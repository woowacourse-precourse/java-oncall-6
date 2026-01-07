package oncall.util;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.DayOfWeek;

import static org.assertj.core.api.Assertions.assertThat;


class DateUtilTest {

    @Test
    @DisplayName("특정 월의 특정 요일의 첫번째 날 반환한다.")
    public void getStartDayWithDayOfWeek() throws Exception {
        // given
        int year = 2026;
        int month = 1;
        DayOfWeek dayOfWeek = DayOfWeek.of(1); // 월

        // when
        int startDayWithDayOfWeek = DateUtil.getStartDayWithDayOfWeek(year, month, dayOfWeek);

        // then
        assertThat(startDayWithDayOfWeek).isEqualTo(5);
    }

    @Test
    @DisplayName("특정 년,월의 마지막 날을 반환한다.")
    public void getLastDayOfMonth() throws Exception {
        // given
        int year = 2026;
        int month = 1;

        // when
        int startDayWithDayOfWeek = DateUtil.getLastDayOfMonth(year, month);

        // then
        assertThat(startDayWithDayOfWeek).isEqualTo(31);
    }

    @ParameterizedTest
    @CsvSource(value = {
            "2026,1,10,true",
            "2026,1,9,false",
    })
    @DisplayName("해당 날짜가 주말인지 여부 반환")
    public void isWeekend(int year, int month, int day, boolean result) throws Exception {
        // when
        boolean weekend = DateUtil.isWeekend(year, month, day);

        // then
        assertThat(weekend).isEqualTo(result);
    }
}