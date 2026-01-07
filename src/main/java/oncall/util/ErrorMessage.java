package oncall.util;

public enum ErrorMessage {
    INVALID_INPUT_FORMAT_ERROR("유효하지 않은 입력 값입니다. 다시 입력해 주세요."),
    INVALID_DAY_OF_WEEK_FORMAT_ERROR("요일 형식이 올바르지 않습니다."),

    ;


    private static final String ERROR_PREFIX = "[ERROR]";


    private final String message;

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return ERROR_PREFIX + " " + message;
    }
}

