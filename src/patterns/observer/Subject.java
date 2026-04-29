package patterns.observer;

public interface Subject {

    void registerObserver(Observer observer, int userId);

    void removeObserver(Observer observer);

    void notifyObservers(String eventMessage);
}
