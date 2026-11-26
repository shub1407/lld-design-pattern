package behavorial.observer;

public interface IObservable {
    void add(IObserver observer);
    void remove(IObserver observer);
    void doNotify(String message);
}
