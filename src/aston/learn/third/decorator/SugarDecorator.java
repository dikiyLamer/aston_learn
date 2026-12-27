package aston.learn.third.decorator;

public class SugarDecorator extends BeverageDecorator {
    public SugarDecorator(Beverage beverage) { super(beverage); }

    @Override
    public double getCost() { return beverage.getCost() + 10.0; }

    @Override
    public String getDescription() { return beverage.getDescription() + ", с сахаром"; }
}
