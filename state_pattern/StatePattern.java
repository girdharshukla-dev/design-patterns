package state_pattern;

class Before {

    enum Status {
        NEW, PAID, SHIPPED, CANCELLED
    }

    static class Order {
        private Status status = Status.NEW;

        void pay() {
            if (status == Status.NEW) {
                status = Status.PAID;
                System.out.println("Paid");
            } else if (status == Status.PAID || status == Status.SHIPPED) {
                System.out.println("Already paid");
            } else {
                System.out.println("Order is cancelled");
            }
        }

        void ship() {
            if (status == Status.NEW) {
                System.out.println("Cannot ship: not paid");
            } else if (status == Status.PAID) {
                status = Status.SHIPPED;
                System.out.println("Shipped");
            } else if (status == Status.SHIPPED) {
                System.out.println("Already shipped");
            } else {
                System.out.println("Order is cancelled");
            }
        }

        void cancel() {
            if (status == Status.NEW) {
                status = Status.CANCELLED;
                System.out.println("Cancelled");
            } else if (status == Status.PAID) {
                status = Status.CANCELLED;
                System.out.println("Cancelled, refund issued");
            } else if (status == Status.SHIPPED) {
                System.out.println("Cannot cancel: already shipped");
            } else {
                System.out.println("Already cancelled");
            }
        }
    }

    void main(String[] args) {
        Order order = new Order();
        order.ship(); // Cannot ship: not paid
        order.pay(); // Paid
        order.ship(); // Shipped
        order.cancel(); // Cannot cancel: already shipped
    }
}

public class StatePattern {

    interface OrderState {
        void pay(Order o);

        void ship(Order o);

        void cancel(Order o);
    }

    static class Order {
        private OrderState state = new NewState();

        void setState(OrderState state) {
            this.state = state;
        }

        void pay() {
            state.pay(this);
        }

        void ship() {
            state.ship(this);
        }

        void cancel() {
            state.cancel(this);
        }
    }

    static class NewState implements OrderState {
        public void pay(Order o) {
            System.out.println("Paid");
            o.setState(new PaidState());
        }

        public void ship(Order o) {
            System.out.println("Cannot ship: not paid");
        }

        public void cancel(Order o) {
            System.out.println("Cancelled");
            o.setState(new CancelledState());
        }

        static class PaidState implements OrderState {
            public void pay(Order o) {
                System.out.println("Already paid");
            }

            public void ship(Order o) {
                System.out.println("Shipped");
                o.setState(new ShippedState());
            }

            public void cancel(Order o) {
                System.out.println("Cancelled, refund issued");
                o.setState(new CancelledState());
            }
        }

        static class ShippedState implements OrderState {
            public void pay(Order o) {
                System.out.println("Already paid");
            }

            public void ship(Order o) {
                System.out.println("Already shipped");
            }

            public void cancel(Order o) {
                System.out.println("Cannot cancel: already shipped");
            }
        }

        static class CancelledState implements OrderState {
            public void pay(Order o) {
                System.out.println("Order is cancelled");
            }

            public void ship(Order o) {
                System.out.println("Order is cancelled");
            }

            public void cancel(Order o) {
                System.out.println("Already cancelled");
            }
        }
    }

    public static void main(String[] args) {
        Order order = new Order();
        order.ship(); // Cannot ship: not paid
        order.pay(); // Paid
        order.ship(); // Shipped
        order.cancel(); // Cannot cancel: already shipped
    }

}
