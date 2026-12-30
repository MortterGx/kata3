package software.ulpgc.katas;

public class ApiException extends Exception {
    public enum Kind {
        HTTP_ERROR,
        CONNECTION_OR_TIMEOUT,
        INVALID_JSON
    }

    private final Kind kind;
    private final int statusCode;

    public ApiException(Kind kind, String message, int statusCode, Throwable cause) {
        super(message, cause);
        this.kind = kind;
        this.statusCode = statusCode;
    }

    public ApiException(Kind kind, String message, int statusCode) {
        this(kind, message, statusCode, null);
    }

    public ApiException(Kind kind, String message, Throwable cause) {
        this(kind, message, -1, cause);
    }

    public Kind kind() {
        return kind;
    }

    public int statusCode() {
        return statusCode;
    }
}
