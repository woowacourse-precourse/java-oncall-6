package oncall;

import oncall.domain.HolidayPolicy;
import oncall.service.OnCallAssignService;
import oncall.view.InputView;
import oncall.view.OutputView;

public class Application {
    public static void main(String[] args) {
        new OnCallAssignRunner(
                new InputView(),
                new OutputView(),
                new OnCallAssignService(new HolidayPolicy())
        ).run();
    }
}
