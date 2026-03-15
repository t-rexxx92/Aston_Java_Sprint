package module3.strategy;

import module3.strategy.routeStrategy.Drive;
import module3.strategy.routeStrategy.Walk;

public class Runner {
    public static void main(String[] args) {

        Navigator navigator = new Navigator("Дом", "Работа");

        double distance = 20.5;

        navigator.setRouteStrategy(new Walk());
        navigator.buildRoute();
        navigator.showEstimatedTime(distance);
        System.out.println("_______________");
        navigator.setRouteStrategy(new Drive());
        navigator.buildRoute();
        navigator.showEstimatedTime(distance);

    }
}
