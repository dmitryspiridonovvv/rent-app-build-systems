package by.gstu.project.company.core;

public class Route {
    private final int id;
    private final String startPoint;
    private final String endPoint;
    private final double distanceInKm;

    public Route(int id, String startPoint, String endPoint, double distanceInKm) {
        this.id = id;
        this.startPoint = startPoint;
        this.endPoint = endPoint;
        this.distanceInKm = distanceInKm;
    }

    public int getId() {
        return id;
    }

    public String getStartPoint() {
        return startPoint;
    }

    public String getEndPoint() {
        return endPoint;
    }

    public double getDistanceInKm() {
        return distanceInKm;
    }

    @Override
    public String toString() {
        return "Маршрут {" +
                "ID=" + id +
                ", Откуда='" + startPoint + '\'' +
                ", Куда='" + endPoint + '\'' +
                ", Расстояние=" + distanceInKm + " км" +
                '}';
    }
}
