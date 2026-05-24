package Q4;
// Owner class
class Owner {

    // Data members
    private String ownerName;
    private String phoneNo;

    // No-argument constructor
    public Owner() {
        ownerName = "Unknown";
        phoneNo = "Not Available";
    }

    // Parameterized constructor
    public Owner(String name, String num) {
        ownerName = name;
        phoneNo = num;
    }

    // Getter methods
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    // Setter methods
    public void setOwnerName(String name) {
        ownerName = name;
    }

    public void setPhoneNo(String num) {
        phoneNo = num;
    }
}

// Bicycle class
class Bicycle {

    // Data member
    private Owner owner;

    // No-argument constructor
    public Bicycle() {
        owner = new Owner();
    }

    // Parameterized constructor
    public Bicycle(String name, String num) {
        owner = new Owner(name, num);
    }

    // Getter method
    public Owner getOwner() {
        return owner;
    }

    // Setter method
    public void setOwner(Owner owner) {
        this.owner = owner;
    }
}


public class Q4 {
}
