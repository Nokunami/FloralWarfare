package nokunami.floral_warfare.api;

public interface ActionRangeSupplier<T> {
    ActionRange get(T t);
}