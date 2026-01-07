package oncall.service;

import oncall.domain.HolidayPolicy;
import oncall.dto.OnCallAssignResponse;
import oncall.dto.OnCallAssignResponse.WorkSchedule;
import oncall.util.Constant;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

import static oncall.util.Constant.YEAR;
import static oncall.util.ErrorMessage.INVALID_DAY_OF_WEEK_FORMAT_ERROR;

public class OnCallAssignService {

    private final HolidayPolicy holidayPolicy;

    public OnCallAssignService(HolidayPolicy holidayPolicy) {
        this.holidayPolicy = holidayPolicy;
    }

    /**
     * 비상 근무표를 만든다.
     */
    public OnCallAssignResponse makeOnCallAssignTable(
            int month, String startDayOfWeek, List<String> weekDayWorkers, List<String> weekendWorkers) {
        int weekDayCursor = 0; // 현재 배정 예정인 평일 근무자(weekDayWorkers의 인덱스)
        int weekendCursor = 0; // 현재 배정 예정인 주말 근무자(weekendWorkers의 인덱스)

        ArrayList<String> editableWeekdayWorkers = getEditableList(weekDayWorkers);
        ArrayList<String> editableWeekendWorkers = getEditableList(weekendWorkers);

        // 시작 요일을 통해 시작 날짜 알기
        int startDay = getStartDay(month, startDayOfWeek);

        List<WorkSchedule> workSchedules = new ArrayList<>();
        // 시작날 부터 해당 월에 마지막 날까지
        for (int day = startDay; day <= getLastDayOfMonth(month); day++) {
            // 해당 날짜가 평일인지 휴일인지
            if(!isHoliday(month, day)) { // 평일인 경우
                String curWorkerName = editableWeekdayWorkers.get(weekDayCursor % editableWeekdayWorkers.size());

                // 2일 연속 근무면 다음 평일 사람과 순서를 변경.
                if(isContinuousWork(workSchedules, curWorkerName)) {
                    // 다음 사람과 순서 변경
                    Collections.swap(editableWeekdayWorkers,
                            weekDayCursor & editableWeekdayWorkers.size(), (weekDayCursor + 1) & editableWeekdayWorkers.size());
                    curWorkerName = editableWeekdayWorkers.get(weekDayCursor & editableWeekdayWorkers.size());
                }
                workSchedules.add(new WorkSchedule(curWorkerName, LocalDate.of(YEAR, month, day), false));
                weekDayCursor++;
            }
            if(isHoliday(month, day)) { // 휴일인 경우
                String curWorkerName = editableWeekendWorkers.get(weekendCursor % editableWeekendWorkers.size());

                // 2일 연속 근무면 다음 휴일 사람과 순서를 변경
                if(isContinuousWork(workSchedules, curWorkerName)) {
                    // 다음 사람과 순서 변경
                    Collections.swap(editableWeekendWorkers,
                            weekendCursor & editableWeekendWorkers.size(), (weekendCursor + 1) & editableWeekendWorkers.size());
                    curWorkerName = editableWeekendWorkers.get(weekendCursor & editableWeekendWorkers.size());
                }
                workSchedules.add(new WorkSchedule(curWorkerName, LocalDate.of(YEAR, month, day), true));
                weekendCursor++;
            }
        }

        return new OnCallAssignResponse(workSchedules);
    }

    private static int getStartDay(int month, String startDayOfWeek) {
        int lastDayOfMonth = getLastDayOfMonth(month);
        for (int i = 1; i <= lastDayOfMonth; i++) {
            DayOfWeek dayOfWeek = LocalDate.of(YEAR, month, i).getDayOfWeek();
            if(dayOfWeek.getDisplayName(TextStyle.NARROW, Locale.KOREAN).equals(startDayOfWeek)) {
                return i;
            }
        }
        throw new IllegalArgumentException(INVALID_DAY_OF_WEEK_FORMAT_ERROR.getMessage());
    }

    private static int getLastDayOfMonth(int month) {
        return YearMonth.of(YEAR, month).atEndOfMonth().getDayOfMonth();
    }

    private boolean isHoliday(int month, int day) {
        return holidayPolicy.isHoliday(YEAR, month, day) || isWeekend(month, day);
    }

    private static boolean isWeekend(int month, int day) {
        boolean isWeekend = false;
        int value = LocalDate.of(YEAR, month, day).getDayOfWeek().getValue();
        if(value == 6 || value == 7) { // 6: 토, 7: 일
            isWeekend = true;
        }
        return isWeekend;
    }

    /**
     * 이틀 연속 근무인지 여부
     */
    private static boolean isContinuousWork(List<WorkSchedule> workSchedules, String curWorkerName) {
        if(workSchedules.isEmpty()) {
            return false;
        }
        WorkSchedule yesterDayWorkSchedule = workSchedules.get(workSchedules.size() - 1);
        return yesterDayWorkSchedule.workerName().equals(curWorkerName);
    }

    private static ArrayList<String> getEditableList(List<String> weekDayWorkers) {
        return new ArrayList<>(weekDayWorkers);
    }
}
