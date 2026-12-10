package pl.advansoft.cottbus.order.util.concurrent;

@FunctionalInterface
public interface SuccessCallback<T> {
    void onSuccess(T result);
}
