package by.gstu.project.company.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RouteServiceTest {

    private TransportService service;

    @BeforeEach
    void setUp() {
        service = new TransportService();
        service.populateInitialData();
    }

    @Test
    void testFilterRoutesByDistance() {
        List<Route> routes = service.filterRoutesByDistance(500.0);

        assertEquals(2, routes.size()); // 182.1 и 363.0
        assertTrue(routes.stream().allMatch(r -> r.getDistanceInKm() <= 500.0));
    }

    @Test
    void testFilterRoutesByDistanceZero() {
        List<Route> routes = service.filterRoutesByDistance(0);
        assertTrue(routes.isEmpty());
    }
}
