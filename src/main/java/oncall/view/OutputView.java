package oncall.view;

import oncall.dto.OnCallAssignResponse;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

import static oncall.dto.OnCallAssignResponse.*;

public class OutputView {

    public void printOnCallTable(OnCallAssignResponse onCallAssignResponse) {
        System.out.println();
        StringBuilder sb = new StringBuilder();
        for (WorkSchedule workSchedule : onCallAssignResponse.workSchedules()) {
            LocalDate workDate = workSchedule.workDate();
            sb.append(workDate.getMonth().getValue()).append("월 "); // 월
            sb.append(workDate.getDayOfMonth()).append("일 "); // 일
            sb.append(workDate.getDayOfWeek().getDisplayName(TextStyle.NARROW, Locale.KOREAN)); // 요일
            if(workSchedule.isHoliday() && isWeekDay(workDate)) { // 휴일이면서 평일인 경우
                sb.append("(휴일)");
            }
            sb.append(" ").append(workSchedule.workerName()).append("\n");
        }
        System.out.print(sb);
    }

    private static boolean isWeekDay(LocalDate workDate) {
        return workDate.getDayOfWeek().getValue() <= 5;
    }

    public void printError(String errorMessage) {
        System.out.println(errorMessage);
    }
}
