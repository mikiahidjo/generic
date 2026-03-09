package Factory;

import Entity.Employee;

public class EmployeFactory {

    public static Employee createEmploye(
            String employeNumber,
            String firstName,
            String lastName,
            double salary) {

        return new Employee.Builder()
                .setEmployeNumber(employeNumber)
                .setFirstName(firstName)
                .setLastName(lastName)
                .setSalary(salary)
                .build();

    }

}
