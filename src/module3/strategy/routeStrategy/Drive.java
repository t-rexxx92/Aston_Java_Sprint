package module3.strategy.routeStrategy;

public class Drive implements RouteStrategy {

    private static final double SPEED = 100.0;

    @Override
    public String buildRoute(String pointA, String pointB) {
        return String.format("Маршрут на машине от %s до %s: ",pointA,pointB);
    }

    @Override
    public double estimateTime(double distance) {
        return distance / SPEED;
    }
}
