package oncall.service;

import oncall.domain.HolidayPolicy;
import oncall.dto.OnCallAssignResponse;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static oncall.dto.OnCallAssignResponse.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class OnCallAssignServiceTest {

    private final OnCallAssignService onCallAssignService = new OnCallAssignService(new HolidayPolicy());

    @Test
    @DisplayName("비상 근무표를 만든다.")
    public void makeOnCallAssignTable() throws Exception {
        // given
        int month = 5;
        String startDayOfWeek = "월";
        List<String> weekDayWorkers = List.of("준팍", "도밥", "고니", "수아", "루루", "글로", "솔로스타", "우코", "슬링키", "참새", "도리");
        List<String> weekendWorkers = List.of("수아", "루루", "글로", "솔로스타", "우코", "슬링키", "참새", "도리", "준팍", "도밥", "고니");

        // when
        OnCallAssignResponse onCallAssignResponse = onCallAssignService.makeOnCallAssignTable(month, startDayOfWeek, weekDayWorkers, weekendWorkers);

        // then
        List<WorkSchedule> workSchedules = onCallAssignResponse.workSchedules();
        assertThat(workSchedules).hasSize(31);
        assertThat(workSchedules).extracting(
                WorkSchedule::workerName
        ).containsExactly(
                "준팍","도밥","고니", "수아", "루루", "수아", "글로", "루루", "글로", "솔로스타",
                "우코", "슬링키", "솔로스타", "우코", "참새", "도리", "준팍", "도밥", "고니", "슬링키",
                "참새", "수아", "루루", "글로", "솔로스타", "우코", "도리", "준팍", "슬링키", "참새", "도리"
        );
    }

}