package repository;

import Entity.Address;
import Entity.Employee;
import Factory.AddressFactory;
import Factory.EmployeFactory;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class EmployeeRepositoryTest {

    private static IEmployeeRepository employeeRepository = EmployeeRepository.getRepository();
    private static Address address1 = AddressFactory.creatAddress("2B","Hugo Street","Cape town","Cape town",
            "7460", "Western cape","South Africa");
    private static Address address2 = AddressFactory.creatAddress("15CB","Monte amiata","Cape town","Cape town", "8000","Western Cape", "South Africa");
    private static Address address3 = AddressFactory.creatAddress("6501G","Thornton","Goodwood","Cape town", "8750","Western Cape","South Africa");

    private static Employee employee1 = EmployeFactory.createEmploye("1254", "Hilary", "nankouo", 8000.00,address1);
    private static Employee employee2 = EmployeFactory.createEmploye("6548", "israel", "christian", 20000.00,address2);
    private static Employee employee3 = EmployeFactory.createEmploye("87956", "ARodrigue", "Ngonga", 10000.00,address3);
    @Test
    void getRepository() {
    }

    @Test
    @Order(1)
    void create() {
        Employee created = employeeRepository.create(employee1);
        assertNotNull(created);
        assertEquals("1254",created.getEmployeNumber());
        System.out.println("Created Employee: " + created);

    }

    @Test
    @Order(2)
    void read() {
        employeeRepository.create(employee2);
        Employee employee = employeeRepository.read("6548");
        assertNotNull(employee);
        assertEquals("6548",employee.getEmployeNumber());
        System.out.println("Read Employee: " + employee);
    }

    @Test
    void update() {
        employeeRepository.create(employee3);
        Employee updatedEmployeee = new Employee.Builder().copy(employee1)
                .setFirstName("Hugo")
                .build();
        assertEquals("Hugo",updatedEmployeee.getFirstName());
        Employee updated = employeeRepository.update(updatedEmployeee);
        assertNotNull(updated);
        System.out.println("Updated Employee: " + updated);
    }

    @Test
    void delete() {
        employeeRepository.create(employee3);
        System.out.println("Deleted Employee: " + employee3);
        boolean deleted = employeeRepository.delete("87956");
        assertTrue(deleted);
    }

    @Test
    void getAllEmployees() {
        List<Employee> employees = employeeRepository.getAllEmployees();
        System.out.println("All Employees: " + employees);
    }

    @Test
    void getAllEmployeesByFirstName() {
        List<Employee> employees = employeeRepository.getAllEmployeesByFirstName("Hugo");
        assertNotNull(employees);
        assertFalse(employees.isEmpty());
        System.out.println("All Employees: " + employees);

    }

    @Test
    void getAllEmployeesBySalary() {
        employeeRepository.create(employee3);
        employeeRepository.create(employee2);
        employeeRepository.create(employee1);
        List<Employee> employees = employeeRepository.getAllEmployeesBySalary(8000.00);
        assertNotNull(employees);
      //  assertFalse(employees.isEmpty());
        System.out.println("All Employees with salary > = 8000.00: " + employees.toString());
    }

    @Test
    void getAllEmployeesNameStartByA() {
        employeeRepository.create(employee3);
        employeeRepository.create(employee2);
        employeeRepository.create(employee1);

        List<Employee> employees = employeeRepository.getAllEmployeesNameStartByA();

        for (Employee employee : employees) {
            assertTrue(employee.getFirstName().toUpperCase().startsWith("A"));
        }

        assertNotNull(employees);
       assertFalse(employees.isEmpty());
        System.out.println("All Employees whose names start with A: " + employees);
    }
}