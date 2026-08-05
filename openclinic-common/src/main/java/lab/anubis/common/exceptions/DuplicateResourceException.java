package lab.anubis.common.exceptions;

public class DuplicateResourceException extends BusinessException {

    private final String message;

    public DuplicateResourceException(final String message) {
        super(message);
        this.message = message;
    }
}
