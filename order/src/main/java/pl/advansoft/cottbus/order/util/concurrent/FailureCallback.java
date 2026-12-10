package pl.advansoft.cottbus.order.util.concurrent;

@FunctionalInterface
public interface FailureCallback {
    void onFailure(Throwable ex);
}
