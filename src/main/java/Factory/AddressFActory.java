package Factory;

import Entity.Address;

public class AddressFActory {
    public Address creatAddress(String addressID,String name,String City,String State,String postalCode){

        return new Address.Builder()
                .setAddressID(addressID)
                .setCity(name)
                .setState(City)
                .setPostalCode(postalCode)
                .setState(State)
                .build();
    }
}
