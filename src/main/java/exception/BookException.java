package exception;

/*
Custom Exception
*/

public class BookException extends RuntimeException {

    public BookException(String message) {
        super(message);
    }
}