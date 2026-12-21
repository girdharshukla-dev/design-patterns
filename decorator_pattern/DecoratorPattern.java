package decorator_pattern;

interface Beverage {
    int cost();
}

class Coffee implements Beverage { 
    public int cost() {
        return 50;
    }
}

class Milk implements Beverage {
    private final Beverage inner;

    public Milk(Beverage b) {
        this.inner = b;
    }

    public int cost() {
        return this.inner.cost() + 10;
    }
}


public class DecoratorPattern {
    public static void main(String[] args) {
        Beverage coffee = new Coffee();
        Beverage milkCoffee = new Milk(coffee);
        System.out.println(milkCoffee.cost());
    }
}
