package co.com.crediya.api.mapper;

public interface MapperEntity<D, T> {
    T toDomain(D dto);
    D toDto(T domain);
}