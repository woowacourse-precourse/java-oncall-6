package oncall;

import oncall.dto.OnCallAssignRequest;
import oncall.util.InputParser;
import oncall.view.InputView;

import java.util.List;

public class OnCallAssignRunner {

    private final InputView inputView;

    public OnCallAssignRunner(InputView inputView) {
        this.inputView = inputView;
    }

    public void run() {

        // 월과 시작 요일 입력(2023년 기준)
        String strOnCallAssign = inputView.readMonthAndDayOfWeek();
        OnCallAssignRequest onCallAssignRequest = InputParser.parseOnCallAssign(strOnCallAssign);

        // 평일 비상 근무 사원 닉네임 입력
        List<String> weekDayWorkers = InputParser.parseWorkers(inputView.readWeekDayWorkers());
        // 휴일 비상 근무 사원 닉네임 입력
        List<String> weekendWorkers = InputParser.parseWorkers(inputView.readWeekendWorkers());

        // 비상 근무표 만들기


    }
}
