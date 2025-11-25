package by.gstu.project.company.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CargoServiceTest {

    private TransportService service;

    @BeforeEach
    void setUp() {
        service = new TransportService();
        service.populateInitialData();
    }

    @Test
    void testFindCargoByClient() {
        Client client = service.getClientById(3);  // АО "СтройМаш"
        List<Cargo> cargoes = service.findCargoByClient(client);

        assertEquals(2, cargoes.size());
        assertTrue(cargoes.stream().allMatch(c -> c.getClientId() == 3));
    }

    @Test
    void testFindCargoByClientNull() {
        List<Cargo> cargoes = service.findCargoByClient(null);
        assertTrue(cargoes.isEmpty());
    }

    @Test
    void testFindCargoByClientNoCargo() {
        Client fakeClient = new Client(10, "Неизвестный");
        List<Cargo> cargoes = service.findCargoByClient(fakeClient);

        assertTrue(cargoes.isEmpty());
    }
}
