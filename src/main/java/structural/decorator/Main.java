package structural.decorator;

public class Main {
    public static void main(String[] args) {
        BaseComponent p=new PlainPizza();
        String des=p.getDescription();
        int cost=p.getCost();

        System.out.println(des);
        System.out.println(cost);

        System.out.println("------Adding decorator(Cheese)-------");
        p=new CheeseDecorator(p);
        des=p.getDescription();
        cost=p.getCost();

        System.out.println(des);
        System.out.println(cost);

        System.out.println("\n\n------Adding decorator(Paneer)-------");
        p=new PaneerDecorator(p);
        des=p.getDescription();
        cost=p.getCost();

        System.out.println(des);
        System.out.println(cost);

        System.out.println("\n\n------Adding decorator(Mushroom)-------");
        p=new MushroomDecorator(p);
        des=p.getDescription();
        cost=p.getCost();

        System.out.println(des);
        System.out.println(cost);



    }
}
