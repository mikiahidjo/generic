package Factory;

import Entity.Address;
import Entity.Employee;

public class EmployeFactory {

    public static Employee createEmploye(
            String employeNumber,
            String firstName,
            String lastName,
            double salary, Address address) {

        return new Employee.Builder()
                .setEmployeNumber(employeNumber)
                .setFirstName(firstName)
                .setLastName(lastName)
                .setSalary(salary)
                .setAddress(address)
                .build();

    }

}
