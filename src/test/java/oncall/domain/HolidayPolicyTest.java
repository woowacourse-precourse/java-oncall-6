package oncall.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;


class HolidayPolicyTest {


    private final HolidayPolicy holidayPolicy = new HolidayPolicy();

    @ParameterizedTest
    @CsvSource(
            value = {
                    "2023,1,1,true",
                    "2023,3,1,true",
                    "2023,5,5,true",
                    "2023,6,6,true",
                    "2023,8,15,true",
                    "2023,10,3,true",
                    "2023,10,9,true",
                    "2023,12,25,true",
                    "2023,12,22,false"
            }
    )
    @DisplayName("해당 연,월,일이 휴일인지 반환한다.")
    public void isHoliday(int year, int month, int day, boolean result) throws Exception {
        // when
        boolean holiday = holidayPolicy.isHoliday(year, month, day);

        // then
        assertThat(holiday).isEqualTo(result);
    }

}