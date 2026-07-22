package lab.anubis.exceptions;

public class NotFoundException extends BusinessException {
    public NotFoundException(final String message) {
        super(message);
    }
}
