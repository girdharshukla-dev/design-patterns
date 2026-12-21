package strategy_pattern;

public class StrategyDemo {
    interface RouteStrategy {
        int minutes(int distanceKm);
    }

    static class Car implements RouteStrategy {
        public int minutes(int distanceKm) {
            return 2 * distanceKm;
        }
    }

    static class Bike implements RouteStrategy {
        public int minutes(int distanceKm) {
            return 4 * distanceKm;
        }
    }

    static class Walk implements RouteStrategy {
        public int minutes(int distanceKm) {
            return 6 * distanceKm;
        }
    }

    static class Navigator {
        private final RouteStrategy strategy;
        public Navigator(RouteStrategy strategy) {
            this.strategy = strategy;
        }

        void showMinutes(int distanceKm) {
            System.out.println(this.strategy.minutes(distanceKm));
        }
    }

    public static void main(String[] args) {
        Navigator navigator = new Navigator(new Bike());
        navigator.showMinutes(20);
    }
}
