package structural.decorator;

public class PaneerDecorator extends BaseDecorator{
    PaneerDecorator(BaseComponent component)
    {
        super(component);
    }
    @Override
    public String getDescription() {
        return component.getDescription()+ ", Paneer";
    }

    @Override
    public int getCost() {

        int baseCost = component.getCost();

        int extraCost = 25;

        int finalCost = baseCost + extraCost;

        System.out.println(
                "PaneerDecorator: Adding Rs "
                        + extraCost
                        + " ----> "
                        + baseCost
                        + " + 25 = "
                        + finalCost
        );

        return finalCost;
    }
}
