package repository;

import Entity.Manager;

import java.util.ArrayList;
import java.util.List;

public class ManagerRepository implements IManagerRepository{
    private static IManagerRepository repository=null;

    private static List<Manager> managers;
    private ManagerRepository(){
        managers=new ArrayList<>();
    }
    private static IManagerRepository getRepository(){
        if(repository==null){
            repository=new ManagerRepository();
        }
        return repository;
    }


    @Override
    public List<Manager> findAllByID() {
        return managers;
    }

    @Override
    public Manager create(Manager manager) {
        boolean success=managers.add(manager);
        if(success){
            return manager;
        }
        return null;
    }

    @Override
    public Manager read(String s) {
        return null;
    }

    @Override
    public Manager update(Manager manager) {
        return null;
    }

    @Override
    public boolean delete(String s) {
        return false;
    }
}
