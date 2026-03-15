package module3.strategy.routeStrategy;

public class Walk implements RouteStrategy {

    private static final double SPEED = 4.5;

    @Override
    public String buildRoute(String pointA, String pointB) {
        return String.format("Пеший маршрут от %s до %s: ",pointA,pointB);
    }

    @Override
    public double estimateTime(double distance) {
        return distance / SPEED;
    }
}
