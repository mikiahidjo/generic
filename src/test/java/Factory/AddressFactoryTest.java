package Factory;

import Entity.Address;
import org.junit.jupiter.api.Test;

class AddressFactoryTest {

    private static Address address ;

    @Test
    void creatAddress() {

  address = AddressFactory.creatAddress("1457","monte amiata", "Cape town","Cape Town","7460","Western Cape","South Africa");
        System.out.println(address.toString());
    }
}