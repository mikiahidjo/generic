package Factory;

import Entity.Address;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AddressFActoryTest {

    private Address address ;

    @Test
    void creatAddress() {
  address = new AddressFActory().creatAddress("1457","monte amiata", "Cape town","Western cape","7460");
        System.out.println(address.toString());
    }
}