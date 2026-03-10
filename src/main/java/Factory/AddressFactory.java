package Factory;

import Entity.Address;

public class AddressFactory {
    public static Address creatAddress(String addressID,String name,String city,String state,String postalCode,String province,String country){

        return new Address.Builder()
                .setAddressID(addressID)
                .setName(name)
                .setCity(city)
                .setState(state)
                .setPostalCode(postalCode)
                .setCountry(province)
                .setPostalCode(country)
                .build();
    }
}
