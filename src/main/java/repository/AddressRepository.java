package repository;

import Entity.Address;

import java.util.ArrayList;
import java.util.List;

public class AddressRepository implements IAddressRepository{

    private static IAddressRepository repository = null;
    private List<Address> addresseLists;

    private AddressRepository(){
        addresseLists = new ArrayList();
    }

    public static IAddressRepository getRepository(){
        if(repository == null){
            repository = new AddressRepository();
        }
        return repository;
    }
/*
*  private static IManagerRepository repository = null;
 private List<Manager> managerList;

 private ManagerRepository(){
     managerList = new ArrayList<>();
 }

 public static IManagerRepository getRepository(){
     if(repository ==null){
         repository = new ManagerRepository();
     }
     return repository;
 }*/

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
    public List<Address> getAllAddresses() {
        return addresseLists;
    }

    @Override
    public List<Address> getAllAddressByProvinces(String province) {
        List<Address> addresses = new ArrayList<>();
        for (Address address : addresseLists){
            if(address.getProvince().equalsIgnoreCase(province)){
                addresses.add(address);
            }
        }
        return addresses;
    }
}
