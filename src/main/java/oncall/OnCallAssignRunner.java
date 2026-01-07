package oncall;

import oncall.dto.OnCallAssignRequest;
import oncall.dto.OnCallAssignResponse;
import oncall.service.OnCallAssignService;
import oncall.util.InputParser;
import oncall.view.InputView;
import oncall.view.OutputView;

import java.util.List;

public class OnCallAssignRunner {

    private final InputView inputView;
    private final OutputView outputView;
    private final OnCallAssignService onCallAssignService;

    public OnCallAssignRunner(InputView inputView, OutputView outputView, OnCallAssignService onCallAssignService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.onCallAssignService = onCallAssignService;
    }

    public void run() {

        // 월과 시작 요일 입력(2023년 기준)
        OnCallAssignRequest onCallAssignRequest = readOnCallAssignRequest();

        // 근무 사원 입력 받기
        WorkerResult result = readWorkers();

        // 비상 근무표 만들기
        OnCallAssignResponse onCallAssignResponse = onCallAssignService.makeOnCallAssignTable(
                onCallAssignRequest.month(), onCallAssignRequest.startDayOfWeek(), result.weekDayWorkers(), result.weekendWorkers());

        // 비상 근무표 출력
        outputView.printOnCallTable(onCallAssignResponse);
    }

    private WorkerResult readWorkers() {
        List<String> weekDayWorkers = null;
        List<String> weekendWorkers = null;

        while (true) {
            try {
                // 평일 비상 근무 사원 닉네임 입력
                weekDayWorkers = InputParser.parseWorkers(inputView.readWeekDayWorkers());
                // 휴일 비상 근무 사원 닉네임 입력
                weekendWorkers = InputParser.parseWorkers(inputView.readWeekendWorkers());
                break;
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
        return new WorkerResult(weekDayWorkers, weekendWorkers);
    }

    private record WorkerResult(List<String> weekDayWorkers, List<String> weekendWorkers) {
    }

    private OnCallAssignRequest readOnCallAssignRequest() {
        while (true) {
            try {
                return InputParser.parseOnCallAssign(inputView.readMonthAndDayOfWeek());
            } catch (IllegalArgumentException e) {
                outputView.printError(e.getMessage());
            }
        }
    }
}
