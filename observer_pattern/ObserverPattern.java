package observer_pattern;

import java.util.ArrayList;
import java.util.List;

class WithoutPattern {

    static class EmailService {
        void send(String msg) {
            System.out.println("EMAIL: " + msg);
        }
    }

    static class SmsService {
        void send(String msg) {
            System.out.println("SMS: " + msg);
        }
    }

    static class Analytics {
        void track(String event) {
            System.out.println("ANALYTICS: " + event);
        }
    }

    static class Order {
        private final EmailService email = new EmailService();
        private final SmsService sms = new SmsService();
        private final Analytics analytics = new Analytics();

        void ship(String id) {
            System.out.println("Order " + id + " shipped");
            email.send("Order " + id + " shipped");
            sms.send("Order " + id + " shipped");
            analytics.track("SHIPPED " + id);
        }
    }
}

class ObserverPattern {
    static class EmailService {
        void send(String msg) {
            System.out.println("EMAIL: " + msg);
        }
    }

    static class SmsService {
        void send(String msg) {
            System.out.println("SMS: " + msg);
        }
    }

    static class Analytics {
        void track(String event) {
            System.out.println("ANALYTICS: " + event);
        }
    }

    interface OrderObserver {
        void onShipped(String id);
    }

    static class Order {
        private final List<OrderObserver> observers = new ArrayList<>();

        void subscribe(OrderObserver o) {
            observers.add(o);
        }

        void ship(String id) {
            for (OrderObserver o : observers) {
                o.onShipped(id);
            }
        }
    }

    public static void main(String[] args) {
        EmailService email = new EmailService();
        SmsService sms = new SmsService();
        Analytics analytics = new Analytics();

        Order order = new Order();

        order.subscribe(id -> email.send("Order " + id + " shipped"));
        order.subscribe(id -> sms.send("Order " + id + " shipped"));
        OrderObserver obj = new OrderObserver() {
            @Override
            public void onShipped(String id) {
                analytics.track("SHIPPED " + id);
            }
        };
        order.subscribe(obj);

        order.ship("A101");
    }
}
