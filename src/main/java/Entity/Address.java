package Entity;

public class Address {
    private String addressID;
    private String Name;
    private String City;
    private String State;
    private String postalCode;

    private Address(){

    }

    public Address(Builder builder) {
        this.addressID=builder.addressID;
        this.Name=builder.Name;
        this.City=builder.City;
        this.State=builder.State;
        this.postalCode=builder.postalCode;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getAddressID() {
        return addressID;
    }

    public String getName() {
        return Name;
    }

    public String getCity() {
        return City;
    }

    public String getState() {
        return State;
    }

    @Override
    public String toString() {
        return "Entity.Address{" +
                "addressID='" + addressID + '\'' +
                ", Name='" + Name + '\'' +
                ", City='" + City + '\'' +
                ", State='" + State + '\'' +
                ", postalCode='" + postalCode + '\'' +
                '}';
    }

    public static class Builder{
        private String addressID;
        private String Name;
        private String City;
        private String State;
        private String postalCode;

        public Builder setAddressID(String addressID){
            this.addressID=addressID;
            return this;
        }
        public Builder setName(String Name){
            this.Name=Name;
            return this;
        }
        public Builder setCity(String City){
            this.City=City;
            return this;
        }
        public Builder setState(String State){
            this.State=State;
            return this;
        }
        public Builder setPostalCode(String postalCode){
            this.postalCode=postalCode;
            return this;
        }
        public Builder copy(Address address){
            this.addressID=address.addressID;
            this.Name=address.Name;
            this.City=address.City;
            this.State=address.State;
            this.postalCode=address.postalCode;
            return this;
        }

        public Address build(){
            return new Address(this);
        }
    }
}
