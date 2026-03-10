package repository;

import Entity.Address;
import Factory.AddressFactory;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class AddressRepositoryTest {

private static IAddressRepository addressRepository  = AddressRepository.getRepository();
private static Address address1 = AddressFactory.creatAddress("2B","Hugo Street","Cape town","Cape town",
        "7460", "Western cape","South Africa");
private static Address address2 = AddressFactory.creatAddress("15CB","Monte amiata","Cape town","Cape town", "8000","Western Cape", "South Africa");
private static Address address3 = AddressFactory.creatAddress("6501G","Thornton","Goodwood","Cape town", "8750","Western Cape","South Africa");

    @Test
    @Order(1)
    void create() {
        Address createdAddress = addressRepository.create(address1);
        assertNotNull(createdAddress);
        assertEquals("2B",address1.getAddressID());
        System.out.println(createdAddress.toString());

    }

    @Test
    @Order(2)
    void read() {
       addressRepository.create(address2);
       Address foundAddress = addressRepository.read("15CB");

        assertNotNull(foundAddress);
        assertEquals("15CB",address2.getAddressID());
        System.out.println("Found address"+foundAddress);
    }

    @Test
    @Order(3)
    void update() {
        addressRepository.create(address3);
        Address updatedAddress = new Address.Builder().copy(address3)
                .setName("New Name")
                .setProvince("New Province")
                .build();
        Address updated = addressRepository.update(updatedAddress);
        assertNotNull(updated);
        System.out.println("Updated address"+updated);

    }

    @Test
    @Order(5)
    void delete() {
        addressRepository.create(address3);
        System.out.println("Deleted address"+address3);
        boolean deleted = addressRepository.delete(address3.getAddressID());
        assertTrue(deleted);

    }

    @Test
    @Order(4)
    void getAllAddresses() {
        System.out.println("Get all addresses" );
        List<Address> addresses = addressRepository.getAllAddresses();
        System.out.println(addresses.toString());

    }

    @Test
    @Order(6)
    void getAllAddressByProvinces() {
                     // Add addresses to repository
//        addressRepository.create(address1);
//        addressRepository.create(address2);
//        addressRepository.create(address3);

        // Call method
        List<Address> addresses = addressRepository.getAllAddresses();

        // Assertions
        assertNotNull(addresses);
        assertTrue(addresses.size() >= 3);
    }


}