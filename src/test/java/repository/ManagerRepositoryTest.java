package repository;

import Entity.Manager;
import Factory.ManagerFactory;
import org.junit.jupiter.api.*;


import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ManagerRepositoryTest {

    private IManagerRepository repository = ManagerRepository.getRepository();
    private static Manager manager1 =   ManagerFactory.createManager("M001", "John", "Smith", "Israe@cput.ac.za", 4500.00);
    private static Manager manager2 = ManagerFactory.createManager("M002", "Miki", "Paul", "212014269@mycput.ac.za", 300.00);;
    private static Manager manager3= ManagerFactory.createManager1("M003", "Sara", "Lee");

    @Test
    void getRepository() {
             }

    @Test
    @Order(1)
    void create() {
        Manager created = repository.create(manager1);

        assertNotNull(created);
        assertEquals("M001", created.getManagerID());
        System.out.println("Created Manager: " + created);
    }

    @Test
    @Order(2)
    void read() {
       repository.create(manager2);
        Manager found = repository.read("M002");

        assertNotNull(found);
        assertEquals("Miki", found.getFisrtName());
        System.out.println("Read Manager: " + found);
    }

    @Test
    @Order(3)
    void update() {
       repository.create(manager3);

        Manager updatedManager = new Manager.Builder().copy(manager3)
                .setFisrtName("Micheal")
                .setLastName("Jones")
                .build();

        assertEquals("Micheal", updatedManager.getFisrtName());
        Manager updated = repository.update(updatedManager);
        assertNotNull(updated);
    }

    @Test
    @Order(5)
    @Disabled
    void delete() {
       repository.create(manager3);
        System.out.println("Deleted Manager: " + manager1);
        boolean deleted = repository.delete("M003");
        assertTrue(deleted);
    }

    @Test
    @Order(4)
    void findAllManager() {
        System.out.println("Find All Managers");
        List<Manager> managerList = repository.findAllManager();
        System.out.println(managerList);
    }
}