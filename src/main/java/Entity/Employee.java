package Entity;

public class Employee {
    private String employeNumber;
    private String firstName;
    private String lastName;
    private double salary;
    private Address address;

   private Employee(){

   }

    // constructor
    public Employee(Builder builder){
       this.employeNumber=builder.employeNumber;
       this.firstName=builder.firstName;
       this.lastName=builder.lastName;
       this.salary=builder.salary;
       this.address = address;
    }

    public String getEmployeNumber() {
        return employeNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public double getSalary() {
        return salary;
    }
    public Address getAddress() {
       return address;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeNumber='" + employeNumber + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", salary=" + salary +
                ", address=" + address +
                '}';
    }

    public static  class Builder{
        private String employeNumber;
        private String firstName;
        private String lastName;
        private double salary;
        private Address address;

        public Builder setEmployeNumber(String employeNumber){
            this.employeNumber = employeNumber;
            return this;
        }
        public Builder setFirstName(String firstName){
            this.firstName = firstName;
            return this;
        }
        public Builder setLastName(String lastName){
            this.lastName = lastName;
            return this;
        }
        public Builder setSalary(double salary){
            this.salary = salary;
            return this;
        }
        public Builder setAddress(Address address){
            this.address = address;
            return this;
        }
        public Builder copy(Employee employe){
            this.employeNumber = employe.employeNumber;
            this.firstName = employe.firstName;
            this.lastName = employe.lastName;
            this.salary = employe.salary;
            this.address = employe.address;
            return this;
        }
        public Employee build(){
            return new Employee(this);
        }
    }
}
