package Entity;

public class Manager {
    private String ManagerID;
    private String fisrtName;
    private String lastName;
    private String email;
    private double Bonus;


    public Manager(Builder builder){
        this.ManagerID=builder.ManagerID;
        this.fisrtName=builder.fisrtName;
        this.lastName=builder.lastName;
        this.email=builder.email;
        this.Bonus=builder.Bonus;
    }

    public String getManagerID() {
        return ManagerID;
    }

    public String getFisrtName() {
        return fisrtName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public double getBonus() {
        return Bonus;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "ManagerID='" + ManagerID + '\'' +
                ", fisrtName='" + fisrtName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", Bonus='" + Bonus + '\'' +
                '}';
    }

    public static class Builder{
        private String ManagerID;
        private String fisrtName;
        private String lastName;
        private String email;
        private double Bonus;



        public Builder setManagerID(String ManagerID){
            this.ManagerID = ManagerID;
            return this;
        }
        public Builder setFisrtName(String fisrtName){
            this.fisrtName = fisrtName;
            return this;
        }
        public Builder setLastName(String lastName){
            this.lastName = lastName;
            return this;
        }
        public Builder setEmail(String email){
            this.email = email;
            return this;
        }
        public Builder setBonus(double Bonus){
            this.Bonus = Bonus;
            return this;
        }
        public Builder copy(Manager manager){
            this.ManagerID = manager.getManagerID();
            this.fisrtName = manager.getFisrtName();
            this.lastName = manager.getLastName();
            this.email = manager.getEmail();
            this.Bonus = manager.getBonus();
            return this;
        }
        public Manager build(){
            return new Manager(this);
        }
    }
}
