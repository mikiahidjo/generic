package repository;

import Entity.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository implements IEmployeeRepository{

 private static IEmployeeRepository repository = null;

 private List<Employee> employeeList;

 private EmployeeRepository(){
     employeeList = new ArrayList<Employee>();
 }
 public static IEmployeeRepository getRepository(){
     if(repository == null){
         repository = new EmployeeRepository();
     }
     return repository;
 }

    @Override
    public Employee create(Employee employee) {
        boolean success = employeeList.add(employee);
        if(success){
            return employee;
        }
        return null;
    }


    @Override
    public Employee read(String id) {
        for (Employee employee : employeeList) {
            if(employee.getEmployeNumber().equals(id)){
                return employee;
            }
        }
        return null;
    }

    @Override
    public Employee update(Employee employee) {
        String id = employee.getEmployeNumber();
        Employee olddEmployee = read(id);
        if(olddEmployee == null){
            return null;
        }
        boolean success = employeeList.remove(olddEmployee);
        if(!success){
            return null;
        }
        return employee;
        /*String id = employee.getEmployeNumber();
            Employee existingEmployee = read(id);

                if (existingEmployee == null) {
                    return null;
                }

                employeeList.remove(existingEmployee);
                employeeList.add(employee);

            return employee;;*/
    }

    @Override
    public boolean delete(String id) {
        Employee employeeID = read(id);
        if(employeeID == null){
            return false;
        }
        return employeeList.remove(employeeID);
    }
    @Override
    public List<Employee> getAllEmployees() {
        return employeeList;
    }

    @Override
    public List<Employee> getAllEmployeesByFirstName(String firstName) {
       List<Employee> result = new ArrayList<>();
       for (Employee employee : employeeList) {
           if(employee.getFirstName().equals(firstName)){
               result.add(employee);
           }
       }
        return result;
    }

    @Override
    public List<Employee> getAllEmployeesBySalary(double salary) {
       List<Employee> result = new ArrayList<>();
       for (Employee employee : employeeList) {
           if(employee.getSalary() == salary){
               result.add(employee);
           }
       }
        return result;
    }

    @Override
    public List<Employee> getAllEmployeesNameStartByA() {
     List<Employee> result = new ArrayList<>();
     for (Employee employee : employeeList) {
         if(employee.getFirstName().startsWith("A")){
             result.add(employee);
         }
     }
        return result;
    }


}
