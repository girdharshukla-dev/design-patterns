package template_pattern;

abstract class Beverage {
    final void prepare() {
        boilWater();
        brew();
        pour();
        addExtras();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }
    private void pour() {
        System.out.println("Poured beverage");
    }

    abstract void brew();
    void addExtras() {}; // optional to override
}

class Tea extends Beverage {
    void brew() { System.out.println("Steeping tea"); }
}

class Coffee extends Beverage {
    void brew()      { System.out.println("Brewing coffee"); }
    @Override
    void addExtras() { System.out.println("Adding milk"); }
}

public class TemplatePattern {
    public static void main(String[] args) {
        new Coffee().prepare();
    }
}
