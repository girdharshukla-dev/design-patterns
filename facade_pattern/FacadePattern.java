package facade_pattern;

class Inventory {
    void reserve(String item) {
        System.out.println("Reserved " + item);
    }
}

class Payment {
    void charge(int amount) {
        System.out.println("Charged " + amount);
    }
}

class Shipping {
    void ship(String item) {
        System.out.println("Shipped " + item);
    }
}

class OrderFacade { 
    private final Inventory inventory = new Inventory();
    private final Payment payment = new Payment();
    private final Shipping shipping = new Shipping();

    void placeOrder(String item, int amount) {
        inventory.reserve(item);
        payment.charge(amount);
        shipping.ship(item);
    }
}

public class FacadePattern {
    public static void main(String[] args) {
        new OrderFacade().placeOrder("something", 10);
    }
}
