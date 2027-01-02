package aston.learn.third.decorator;

public class SimpleCoffee implements Beverage {
    @Override
    public double getCost() { return 100.0; }

    @Override
    public String getDescription() { return "Простой кофе"; }
}