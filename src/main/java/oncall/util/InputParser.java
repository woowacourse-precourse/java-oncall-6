package oncall.util;

import oncall.dto.OnCallAssignDto;

import static oncall.util.ErrorMessage.INVALID_INPUT_FORMAT_ERROR;

public class InputParser {

    public static OnCallAssignDto parseOnCallAssign(String strOnCallAssign) {

        String[] split = strOnCallAssign.split(",", -1);
        validateLength(split.length); // 길이 검증

        return new OnCallAssignDto(validateAndGetMonth(split[0]), validateAndGetDayOfWeek(split[1]));
    }

    private static int validateAndGetMonth(String strMonth) {
        try {
            int month = Integer.parseInt(strMonth);

            if (month < 1 || month > 12) {
                throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
            }
            return month;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
        }
    }

    private static void validateLength(int length) {
        if (length != 2) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
        }
    }

    private static String validateAndGetDayOfWeek(String dayOfWeek) {
        if ("월".equals(dayOfWeek) ||
                "화".equals(dayOfWeek) ||
                "수".equals(dayOfWeek) ||
                "목".equals(dayOfWeek) ||
                "금".equals(dayOfWeek) || 
                "토".equals(dayOfWeek) ||
                "일".equals(dayOfWeek)
        ) {
            return dayOfWeek;
        }
        throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
    }
}
