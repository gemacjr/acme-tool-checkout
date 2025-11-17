package exception;

public class InvalidDiscountPercentException extends RuntimeException {
    public InvalidDiscountPercentException(String message) {
        super(message);
    }
}
