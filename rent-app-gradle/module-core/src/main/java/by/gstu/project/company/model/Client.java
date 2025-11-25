package by.gstu.project.company.model;

import java.util.Objects;

public class Client {
    private final int id;
    private final String name;

    public Client(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Клиент {" +
                "ID=" + id +
                ", Имя='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Client)) return false;
        return id == ((Client) o).id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
