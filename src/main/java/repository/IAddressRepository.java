package repository;

import Entity.Address;

import java.util.List;

public interface IAddressRepository extends IRepository<Address, String>{

    List<Address> getAllAddresses();
    List<Address> getAllAddressByProvinces(String province);
}
