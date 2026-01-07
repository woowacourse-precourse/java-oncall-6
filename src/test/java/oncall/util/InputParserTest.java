package oncall.util;

import oncall.dto.OnCallAssignRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static oncall.util.ErrorMessage.INVALID_INPUT_FORMAT_ERROR;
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
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @Test
    @DisplayName("월, 요일외에 문자열이 존재하면 에러 발생.")
    public void parseOnCallAssign_fail2() throws Exception {
        // given
        String strOnCallAssign = "13,월,의미무";

        // when // then
        assertThatThrownBy(() -> InputParser.parseOnCallAssign(strOnCallAssign))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @Test
    @DisplayName("요일이 월~일이 아니면 에러 발생")
    public void parseOnCallAssign_fail3() throws Exception {
        // given
        String strOnCallAssign = "12,없는요일";

        // when // then
        assertThatThrownBy(() -> InputParser.parseOnCallAssign(strOnCallAssign))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }
    
    @Test
    @DisplayName("문자열 형태의 근무자 목록을 리스트로 변환한다.")
    public void parseWorkers_success() throws Exception {
        // given
        String strWorkers = "준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리";
        
        // when
        List<String> workers = InputParser.parseWorkers(strWorkers);

        // then
        assertThat(workers).hasSize(11)
                .containsExactly("준팍", "도밥", "고니", "수아", "루루", "글로", "솔로스타", "우코", "슬링키", "참새", "도리");
    }

    @ParameterizedTest
    @CsvSource(value = {
            "준팍,도밥,고니",
            "준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리,준팍,도밥,고니,수아,루루,글로,솔로스타,우코," +
                    "슬링키,참새,도리,준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리,준팍,도밥,고니,수아," +
                    "루루,글로,솔로스타,우코,슬링키,참새,도리"
    })
    @DisplayName("근무자가 5~35명이 아니면 에러가 발생한다.")
    public void parseWorkers_fail1(String strWorkers) throws Exception {
        // when // then
        assertThatThrownBy(() -> InputParser.parseWorkers(strWorkers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @ParameterizedTest
    @CsvSource(value = {
            "준팍,도밥,고니,수아,루루, ", // 0자
            "준팍,도밥,고니,수아,루루,크리스티아누", // 6자
    })
    @DisplayName("근무자의 닉네임의 길이가 1자이상 5자이하가 아니면 에러가 발생한다.")
    public void parseWorkers_fail2(String strWorkers) throws Exception {
        // when // then
        assertThatThrownBy(() -> InputParser.parseWorkers(strWorkers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }

    @ParameterizedTest
    @CsvSource(value = {
            "준팍,도밥,고니,수아,루루,고니"
    })
    @DisplayName("근무자의 닉네임이 중복되면 에러가 발생한다.")
    public void parseWorkers_fail3(String strWorkers) throws Exception {
        // when // then
        assertThatThrownBy(() -> InputParser.parseWorkers(strWorkers))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }




}