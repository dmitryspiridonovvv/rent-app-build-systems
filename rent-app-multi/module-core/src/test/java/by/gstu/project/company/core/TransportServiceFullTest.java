package by.gstu.project.company.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TransportServiceFullTest {

    private TransportService service;

    @BeforeEach
    void setup() {
        service = new TransportService();
        service.populateInitialData();
    }

    @Test
    void testPopulateInitialDataLoaded() {
        // Проверим загрузку клиентов через поиск по ID
        assertNotNull(service.getClientById(1));
        assertNotNull(service.getClientById(2));
        assertNotNull(service.getClientById(3));
    }

    @Test
    void testFindCargoByClient() {
        Client client3 = service.getClientById(3);
        List<Cargo> cargoes = service.findCargoByClient(client3);

        assertEquals(2, cargoes.size());  // Стройматериалы + Запчасти
    }

    @Test
    void testFindCargoByClientNotFound() {
        Client fake = new Client(999, "Неизвестный");
        List<Cargo> cargoes = service.findCargoByClient(fake);

        assertTrue(cargoes.isEmpty());
    }

    @Test
    void testFilterRoutesByDistance() {
        List<Route> routes = service.filterRoutesByDistance(400.0);

        // Подходят маршруты 202 (182.1 км) и 204 (363 км)
        assertEquals(2, routes.size());
    }

    @Test
    void testFilterRoutesByDistanceNone() {
        List<Route> routes = service.filterRoutesByDistance(100.0);
        assertTrue(routes.isEmpty());
    }
}
