package oncall.util;

import oncall.dto.OnCallAssignRequest;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static oncall.util.ErrorMessage.INVALID_INPUT_FORMAT_ERROR;

public class InputParser {

    /**
     * 문자열 형태의 월과 요일을 OnCallAssignRequest 형태로 변환
     */
    public static OnCallAssignRequest parseOnCallAssign(String strOnCallAssign) {

        String[] split = strOnCallAssign.split(",", -1);
        validateLength(split.length); // 길이 검증

        return new OnCallAssignRequest(validateAndGetMonth(split[0].trim()), validateAndGetDayOfWeek(split[1].trim()));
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

    /**
     * 문자열 형태의 근무자 목록을 리스트로 변환한다.
     */
    public static List<String> parseWorkers(String strWorkers) {

        List<String> workerList = Arrays.stream(strWorkers.split(",", -1))
                .map(String::trim)
                .toList();

        validateWorkerLength(workerList.size()); // 길이 검증
        validateWorkerNicknameLength(workerList); // 닉네임길이 검증
        validateWorkerNicknameDuplicate(workerList); // 닉네임 중복 검증

        return workerList;
    }

    private static void validateWorkerLength(int size) {
        if(size < 5 || size > 35) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
        }
    }

    private static void validateWorkerNicknameLength(List<String> workerList) {
        for (String nickname : workerList) {
            if(nickname.isBlank() || nickname.length() > 5) {
                throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
            }
        }
    }

    private static void validateWorkerNicknameDuplicate(List<String> workerList) {
        Set<String> workerSet = new HashSet<>(workerList);
        if(workerSet.size() != workerList.size()) {
            throw new IllegalArgumentException(INVALID_INPUT_FORMAT_ERROR.getMessage());
        }
    }
}
