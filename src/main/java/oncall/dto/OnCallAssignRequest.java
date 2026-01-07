package oncall.dto;

public record OnCallAssignRequest(
        int month,
        String startDayOfWeek
) {
}
