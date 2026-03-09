package Factory;

import Entity.Employee;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeFactoryTest {

    private Employee employee, employee2;
    @BeforeEach
    void setUp() {
        employee = EmployeFactory.createEmploye("1254", "asSS", "aSSS", 200.00);
        employee = EmployeFactory.createEmploye("", "", "",0.0);

    }

    @Test
    @Order(1)
    void createEmploye() {
        assertNotNull(employee);
    }
    @Test
    @Order(2)
    void createEmployee2Fails() {
        assertNotNull(employee2);

    }
}