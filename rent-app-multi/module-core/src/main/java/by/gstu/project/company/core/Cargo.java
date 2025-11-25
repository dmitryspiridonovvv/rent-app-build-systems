package by.gstu.project.company.core;

public class Cargo {
    private final int id;
    private final String description;
    private final double weight;
    private final int clientId; // Внешний ключ для связи с клиентом

    public Cargo(int id, String description, double weight, int clientId) {
        this.id = id;
        this.description = description;
        this.weight = weight;
        this.clientId = clientId;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }

    public int getClientId() {
        return clientId;
    }

    @Override
    public String toString() {
        return "Груз {" +
                "ID=" + id +
                ", Описание='" + description + '\'' +
                ", Вес=" + weight +
                ", ID клиента=" + clientId +
                '}';
    }
}