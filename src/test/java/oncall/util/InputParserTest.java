package oncall.util;

import oncall.dto.OnCallAssignRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputParserTest {

    @ParameterizedTest
    @CsvSource(
            value = {
                    "5,월|5|월",
                    "5,화|5|화",
                    "5,수|5|수",
                    "5,목|5|목",
                    "5,금|5|금",
                    "5,토|5|토",
                    "5,일|5|일",
                    "1,일|1|일",
                    "2,일|2|일",
                    "3,일|3|일",
                    "4,일|4|일",
                    "6,일|6|일",
                    "7,일|7|일",
                    "8,일|8|일",
                    "9,일|9|일",
                    "10,일|10|일",
                    "11,일|11|일",
                    "12,일|12|일",
            },
            delimiter = '|'
    )
    @DisplayName("문자열 형태의 월과 요일을 OnCallAssignRequest 형태로 변환한다. ")
    public void parseOnCallAssign_success(String strOnCallAssign, int month, String startDayOfWeek) throws Exception {
        // when
        OnCallAssignRequest onCallAssignRequest = InputParser.parseOnCallAssign(strOnCallAssign);

        // then
        assertThat(onCallAssignRequest.month()).isEqualTo(month);
        assertThat(onCallAssignRequest.startDayOfWeek()).isEqualTo(startDayOfWeek);
    }

    @Test
    @DisplayName("월이 1~12가 아니면 에러가 발생한다.")
    public void parseOnCallAssign_fail1() throws Exception {
        // given
        String strOnCallAssign = "13,월";

        // when // then
        assertThatThrownBy(() -> InputParser.parseOnCallAssign(strOnCallAssign))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @Test
    @DisplayName("월, 요일외에 문자열이 존재하면 에러 발생.")
    public void parseOnCallAssign_fail2() throws Exception {
        // given
        String strOnCallAssign = "13,월,의미무";

        // when // then
        assertThatThrownBy(() -> InputParser.parseOnCallAssign(strOnCallAssign))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @Test
    @DisplayName("요일이 월~일이 아니면 에러 발생")
    public void parseOnCallAssign_fail3() throws Exception {
        // given
        String strOnCallAssign = "12,없는요일";

        // when // then
        assertThatThrownBy(() -> InputParser.parseOnCallAssign(strOnCallAssign))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.INVALID_INPUT_FORMAT_ERROR.getMessage());
    }
    
    @Test
    @DisplayName("문자열 형태의 근무자 목록을 리스트로 변환한다.")
    public void parseWorkers() throws Exception {
        // given
        
        // when
        
        // then
    }

}