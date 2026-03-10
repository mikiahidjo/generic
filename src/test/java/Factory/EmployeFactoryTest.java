package Factory;

import Entity.Address;
import Entity.Employee;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeFactoryTest {

    private Employee employee, employee2;
    private Address address = AddressFactory.creatAddress("1457","monte amiata", "Cape town","Cape Town","7460","Western Cape","South Africa");

    @BeforeEach
    void setUp() {
        employee = EmployeFactory.createEmploye("1254", "asSS", "aSSS", 200.00,address);
        employee = EmployeFactory.createEmploye("", "", "",0.0,address);

    }

    @Test
    @Order(1)
    void createEmploye() {
        assertNotNull(employee);
    }
    @Test
    @Order(2)
    void createEmployee2Fails() {
        assertNull(employee2);

    }
}