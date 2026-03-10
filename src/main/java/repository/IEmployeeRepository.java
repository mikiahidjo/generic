package repository;

import Entity.Employee;

import java.util.List;

public interface IEmployeeRepository extends IRepository<Employee, String >{

    List<Employee> getAllEmployees();
    List<Employee>getAllEmployeesByFirstName(String firstName);
    List <Employee>getAllEmployeesBySalary(double salary);
    List <Employee>getAllEmployeesNameStartByA();
}
