package structural.decorator;

// One component
public class PlainPizza implements BaseComponent {
    @Override
    public String getDescription() {
        return "Plain Pizza";
    }

    @Override
    public int getCost() {
        return 100;
    }
}
