package structural.decorator;

public class MushroomDecorator extends BaseDecorator{
    public MushroomDecorator(BaseComponent component) {
        super(component);
    }

    @Override
    public String getDescription() {
        return component.getDescription()+" , mushroom";
    }

    @Override
    public int getCost() {

        int baseCost = component.getCost();

        int extraCost = 30;

        int finalCost = baseCost + extraCost;

        System.out.println(
                "CheeseDecorator: Adding Rs "
                        + extraCost
                        + " ----> "
                        + baseCost
                        + " + 30 = "
                        + finalCost
        );

        return finalCost;
    }
}
