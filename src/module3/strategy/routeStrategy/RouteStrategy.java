package module3.strategy.routeStrategy;

public interface RouteStrategy {

    String buildRoute(String pointA, String pointB);
    double estimateTime(double distance);

}
