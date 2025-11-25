package by.gstu.project.company.cli;

import by.gstu.project.company.core.Cargo;
import by.gstu.project.company.core.Client;
import by.gstu.project.company.core.Route;
import by.gstu.project.company.core.TransportService;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        TransportService service = new TransportService();

        service.populateInitialData();

        System.out.println("--- Демонстрация работы приложения 'Транспортная компания' ---\n");

        // Демонстрация операции №1: Поиск грузов по клиенту
        System.out.println("--- 1. Поиск грузов по клиенту ---");
        int clientIdToFind = 3; // Ищем грузы для клиента с ID=3 (АО 'СтройМаш')
        Client client = service.getClientById(clientIdToFind);

        if (client != null) {
            System.out.println("Найденные грузы для клиента: " + client.getName());
            List<Cargo> clientCargoes = service.findCargoByClient(client);
            if (clientCargoes.isEmpty()) {
                System.out.println("У данного клиента нет зарегистрированных грузов.");
            } else {
                clientCargoes.forEach(System.out::println);
            }
        } else {
            System.out.println("Клиент с ID=" + clientIdToFind + " не найден.");
        }

        System.out.println("\n----------------------------------------------------------\n");

        // Демонстрация операции №2: Фильтрация маршрутов по расстоянию
        System.out.println("--- 2. Фильтрация маршрутов по расстоянию ---");
        double maxDistance = 500.0; // Ищем маршруты не длиннее 500 км
        System.out.println("Найденные маршруты с расстоянием не более " + maxDistance + " км:");

        List<Route> shortRoutes = service.filterRoutesByDistance(maxDistance);
        if (shortRoutes.isEmpty()) {
            System.out.println("Маршруты, удовлетворяющие условию, не найдены.");
        } else {
            shortRoutes.forEach(System.out::println);
        }
    }
}