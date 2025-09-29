public class ObserverPattern {
    public static void main(String[] args) {
        // Example usage of the Observer Pattern
        Subject subject = new Subject();
        
        Observer observer1 = new ConcreteObserver("Observer 1");
        Observer observer2 = new ConcreteObserver("Observer 2");
        
        subject.attach(observer1);
        subject.attach(observer2);
        
        subject.notifyObservers("State changed!");
    }
}
