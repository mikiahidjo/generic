import Entity.Address;
import Entity.Employee;
import Entity.Manager;

public class Main1 {
    public static void main(String[] args) {
//        Employe e1 = new Employe("2451","Israel","Christian", 2015.00);
//        Employe e2 = new Employe("2451","Israel","Christian" );
//        Employe e3 = new Employe("2451","Christian");

        Employee e = new Employee.Builder().setEmployeNumber("12435")
                                         .setFirstName("Israel")
                                         .setLastName("Chris")
                .setSalary(2000.00).build();
        System.out.println(e.toString());

        Employee e2 = new Employee.Builder().setFirstName("Burger").setEmployeNumber("2456").build();
        System.out.println(e2.toString());

        Address a = new Address.Builder().build();
        System.out.println(a.toString());

        Address a2 = new Address.Builder().setAddressID("75646").build();
        System.out.println(a2.toString());
        Manager m  = new Manager.Builder()
                .setManagerID("123")
                .setBonus(2000.00)
                .build();
        System.out.println(m.toString());
    }
}
