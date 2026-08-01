package nokunami.floral_warfare.api;

public interface ActionIntervalSupplier<T> {
    ActionInterval get(T t);
}