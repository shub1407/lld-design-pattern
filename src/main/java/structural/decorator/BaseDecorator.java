package structural.decorator;

// It is a plain decorator
public abstract class BaseDecorator implements BaseComponent{
    BaseComponent component;
    public BaseDecorator(BaseComponent component) {
        this.component = component;
    }
}
