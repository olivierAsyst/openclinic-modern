package lab.anubis.common.exceptions;

public class ResourceNotFoundException extends BusinessException {
    public ResourceNotFoundException(final String message) {
        super(message);
    }
}
