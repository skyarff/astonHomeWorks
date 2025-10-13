package tryCatch;

import java.io.IOException;

public class CustomIOException extends IOException {
    // Конструктор с сообщением
    public CustomIOException(String message) {
        super(message);
    }

    public CustomIOException(String message, Throwable cause) {
        super(message, cause);
    }

    public String getMessage() {
        return "CustomIOException: " + super.getMessage();
    }
}
