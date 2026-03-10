package repository;

import Entity.Manager;

import java.util.ArrayList;
import java.util.List;

public class ManagerRepository implements IManagerRepository{
 private static IManagerRepository repository = null;
 private List<Manager> managerList;

 private ManagerRepository(){
     managerList = new ArrayList<>();
 }

 public static IManagerRepository getRepository(){
     if(repository ==null){
         repository = new ManagerRepository();
     }
     return repository;
 }

    @Override
    public Manager create(Manager manager) {
     boolean success = managerList.add(manager);
    if(success){
        return manager;
    }
    return null;
    }

    @Override
    public Manager read(String id) {
        for (Manager manager : managerList) {
            if(manager.getManagerID().equals(id)){
                return manager;
            }
        }
        return null;
    }

    @Override
    public Manager update(Manager manager) {
        String id = manager.getManagerID();
        Manager oldManager = read(id);
        if(oldManager == null){
            return null;
        }
        managerList.remove(oldManager);
        managerList.add(manager);
        return manager;
    }

    @Override
    public boolean delete(String s) {
        Manager managerId = read(s);
        if(managerId == null)
            return false;
        return managerList.remove(managerId);
    }

    @Override
    public List<Manager> findAllManager() {
        return managerList;
    }
}
