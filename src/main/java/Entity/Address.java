package Entity;

public class Address {
    private String addressID;
    private String name;
    private String city;
    private String state;
    private String postalCode;
    private String province;
    private String country;

    private Address(){

    }

    public Address(Builder builder) {
        this.addressID=builder.addressID;
        this.name=builder.name;
        this.city=builder.city;
        this.province=builder.province;
        this.country=builder.country;
        this.state=builder.state;
        this.postalCode=builder.postalCode;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getAddressID() {
        return addressID;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getProvince() {
        return province;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "Address{" +
                "addressID='" + addressID + '\'' +
                ", Name='" + name + '\'' +
                ", City='" + city + '\'' +
                ", State='" + state + '\'' +
                ", postalCode='" + postalCode + '\'' +
                ", province='" + province + '\'' +
                ", country='" + country + '\'' +
                '}';
    }

    public static class Builder{
        private String addressID;
        private String name;
        private String city;
        private String state;
        private String province;
        private String country;
        private String postalCode;

        public Builder setAddressID(String addressID){
            this.addressID=addressID;
            return this;
        }
        public Builder setName(String name){
            this.name=name;
            return this;
        }
        public Builder setCity(String city){
            this.city=city;
            return this;
        }
        public Builder setState(String state){
            this.state=state;
            return this;
        }
        public Builder setPostalCode(String postalCode){
            this.postalCode=postalCode;
            return this;
        }
        public Builder setProvince(String province){
            this.province=province;
            return this;
        }
        public Builder setCountry(String country){
            this.country=country;
            return this;
        }
        public Builder copy(Address address){
            this.addressID=address.addressID;
            this.name=address.name;
            this.city=address.city;
            this.state=address.state;
            this.postalCode=address.postalCode;
            this.province=address.province;
            this.country=address.country;

            return this;
        }

        public Address build(){
            return new Address(this);
        }
    }
}
