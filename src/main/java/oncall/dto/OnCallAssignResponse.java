package oncall.dto;

import java.time.LocalDate;
import java.util.List;

public record OnCallAssignResponse(
        List<WorkSchedule> workSchedules
) {

    public record WorkSchedule(
            String workerName,
            LocalDate workDate,
            boolean isHoliday
    ) {

    }
}
