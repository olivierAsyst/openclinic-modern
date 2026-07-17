package lab.anubis.common;

public interface BasicService<I, O> {
    O create(final I request);
    O update(final String id, final I request);
    PageResponse<O> findAll(final int page, final int size);
    O findById(final String id);
    void delete(final String id);
}