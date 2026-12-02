package club.model;

public class FreezeLimitException extends Exception {
    public FreezeLimitException(String msg) {
        super(msg);
    }
}
