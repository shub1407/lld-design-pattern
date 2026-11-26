package behavorial.observer;

public class Subscriber implements IObserver{
    private String name;

    public Subscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String msg) {
        System.out.println("Hello "+name+", New video Alert!! "+msg);
    }
}
