package module3.strategy;

import module3.strategy.routeStrategy.RouteStrategy;

public class Navigator {

    private RouteStrategy strategy;
    private String pointA;
    private String pointB;

    public Navigator(String pointA, String pointB) {
        this.pointA = pointA;
        this.pointB = pointB;
    }

    public void setRouteStrategy(RouteStrategy strategy) {
        this.strategy = strategy;
        System.out.println("Cпособ передвижения: " +
                strategy.getClass().getSimpleName().replace("Strategy", ""));
    }

    public void buildRoute() {
        if (this.strategy == null) {
            throw new IllegalStateException("Сначала выберите способ передвижения!");
        }
        System.out.println("Маршрут построен");
        System.out.println(strategy.buildRoute(pointA, pointB));
    }

    public void showEstimatedTime(double distance) {
        if (strategy == null) {
            throw new IllegalStateException("Сначала выберите способ передвижения!");
        }

        double hours = strategy.estimateTime(distance);
        int minutes = (int) (hours * 60);

        System.out.printf("Расчетное время в пути: %d ч %d мин (%s)\n",
                minutes / 60, minutes % 60,
                strategy.getClass().getSimpleName());
    }

}
