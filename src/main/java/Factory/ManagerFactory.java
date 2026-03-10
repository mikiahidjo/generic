package Factory;

import Entity.Manager;

public class ManagerFactory {
    public static Manager createManager(String ManagerID,String fisrtName,String lastName, String email, double bonus){
        return new Manager.Builder()
                .setManagerID(ManagerID)
                .setFisrtName(fisrtName)
                .setLastName(lastName)
                .setEmail(email)
                .setBonus(bonus)
                .build();
    }


    public static Manager createManager1(String number, String firstname, String lastname) {
        return new Manager.Builder()
                .setManagerID(number)
                .setFisrtName(firstname)
                .setLastName(lastname)
                .build();
    }
}
