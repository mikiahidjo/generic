package Factory;

import Entity.Manager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ManagerFactoryTest {
 private static Manager manager, manager1;
    @Test
    void createManager() {
        manager = ManagerFactory.createManager("4567","Israel","cris","CPUT.AC.ZA",2000);
        System.out.println(manager.toString());
        manager1 = ManagerFactory.createManager("546","Chris", "Israel");
        assertNotNull(manager1);
    }
}