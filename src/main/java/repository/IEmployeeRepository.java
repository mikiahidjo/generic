package repository;

import Entity.Employee;

import java.util.List;

public interface IEmployeeRepository extends IRepository<Employee, String >{
    List<Employee> getAllEmployees();
}
