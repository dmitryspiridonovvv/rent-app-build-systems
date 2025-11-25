package by.gstu.project.company.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ClientServiceTest {

    private TransportService service;

    @BeforeEach
    void setUp() {
        service = new TransportService();
        service.populateInitialData();
    }

    @Test
    void testGetClientByIdExists() {
        Client client = service.getClientById(3);
        assertNotNull(client);
        assertEquals(3, client.getId());
        assertEquals("АО 'СтройМаш'", client.getName());
    }

    @Test
    void testGetClientByIdNotExists() {
        Client client = service.getClientById(999);
        assertNull(client);
    }
}
