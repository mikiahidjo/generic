package repository;

import Entity.Address;
import Entity.Employee;

import java.util.ArrayList;
import java.util.List;

public class AddressRepository implements IAddressRepository{

    private IAddressRepository repository = null;
    private List<Address> addresseLists;

    private AddressRepository(){
        addresseLists = new ArrayList<Address>();
    }

    private IAddressRepository getAddressRepository(){
        if(repository == null){
            repository = new AddressRepository();
        }
        return repository;
    }


    @Override
    public Address create(Address address) {
       boolean success = addresseLists.add(address);
       if(!success){
           return null;
       }
       return address;
    }

    @Override
    public Address read(String id) {
        for(Address address : addresseLists){
            if(address.getAddressID().equals(id)){
                return address;
            }
        }
        return null;
    }

    @Override
    public Address update(Address address) {
       String id = address.getAddressID();
       Address oldAddress = read(id);
       if(oldAddress == null){
           return null;
       }
       addresseLists.remove(oldAddress);
       addresseLists.add(address);
       return address;
    }

    @Override
    public boolean delete(String id) {
       Address address = read(id);
       if(address == null){
           return false;
       }
       return addresseLists.remove(address);
    }

    @Override
    public List<Address> getAllAddress() {
        return addresseLists;
    }
}
