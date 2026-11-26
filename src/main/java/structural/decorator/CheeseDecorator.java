package structural.decorator;

public class CheeseDecorator extends BaseDecorator{

    CheeseDecorator(BaseComponent component)
    {
        super(component);
    }
    @Override
    public String getDescription() {
        return component.getDescription()+" , Cheese";
    }

    @Override
    public int getCost() {

        int baseCost = component.getCost();

        int extraCost = 20;

        int finalCost = baseCost + extraCost;

        System.out.println(
                "CheeseDecorator: Adding Rs "
                        + extraCost
                        + " ----> "
                        + baseCost
                        + " + 20 = "
                        + finalCost
        );

        return finalCost;
    }
}
