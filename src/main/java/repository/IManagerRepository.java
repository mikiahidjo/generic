package repository;

import Entity.Manager;

import java.util.List;

public interface IManagerRepository extends IRepository<Manager,String>{

    List<Manager> findAllManager();
}
