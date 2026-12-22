package adapter_pattern;

interface PaymentProcessor {
    void pay(int rupees);
}

// this third party sdk uses dollars, but in our code we use rupees
// so we will need an adapter
class ThirdPartySdk {
    void makePayment(long dollars) {
        System.out.println("Paid " + dollars + " in dollars");
    }
}

class ThirdPartyAdapter implements PaymentProcessor {
    private final ThirdPartySdk thirdPartySdk;

    ThirdPartyAdapter(ThirdPartySdk sdk) {
        this.thirdPartySdk = sdk;
    }

    public void pay(int rupees) {
        thirdPartySdk.makePayment(rupees * 90);
    }
}

public class AdapterPattern {
    public static void main(String[] args) {
        PaymentProcessor processor = new ThirdPartyAdapter(new ThirdPartySdk());
        processor.pay(500);
    }
}
