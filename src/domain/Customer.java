package domain;

public class Customer {
    private String id;
    private String name;
    private String email;
    private String contactNumber;

    public Customer(String id, String name, String email, String contactNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.contactNumber = contactNumber;
    }
}
