package by.gstu.project.company.service;

import by.gstu.project.company.model.Cargo;
import by.gstu.project.company.model.Client;
import by.gstu.project.company.model.Route;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TransportService {

    private final List<Client> clients = new ArrayList<>();
    private final List<Cargo> cargoes = new ArrayList<>();
    private final List<Route> routes = new ArrayList<>();

    public void populateInitialData() {
        Client client1 = new Client(1, "ООО 'Рога и копыта'");
        Client client2 = new Client(2, "ИП Иванов И.И.");
        Client client3 = new Client(3, "АО 'СтройМаш'");
        clients.add(client1);
        clients.add(client2);
        clients.add(client3);

        cargoes.add(new Cargo(101, "Стройматериалы", 2000.5, client3.getId()));
        cargoes.add(new Cargo(102, "Канцтовары", 150.0, client1.getId()));
        cargoes.add(new Cargo(103, "Бытовая техника", 800.0, client2.getId()));
        cargoes.add(new Cargo(104, "Запчасти для станков", 1200.0, client3.getId()));
        cargoes.add(new Cargo(105, "Офисная мебель", 550.0, client1.getId()));

        routes.add(new Route(201, "Москва", "Санкт-Петербург", 705.6));
        routes.add(new Route(202, "Москва", "Тула", 182.1));
        routes.add(new Route(203, "Новосибирск", "Омск", 645.0));
        routes.add(new Route(204, "Екатеринбург", "Пермь", 363.0));
        routes.add(new Route(205, "Москва", "Воронеж", 516.0));
    }

    public List<Cargo> findCargoByClient(Client client) {
        if (client == null) return new ArrayList<>();
        return cargoes.stream()
                .filter(c -> c.getClientId() == client.getId())
                .collect(Collectors.toList());
    }

    public List<Route> filterRoutesByDistance(double maxDistance) {
        return routes.stream()
                .filter(r -> r.getDistanceInKm() <= maxDistance)
                .collect(Collectors.toList());
    }

    public Client getClientById(int id) {
        return clients.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
