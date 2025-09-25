package com.example;

public class Contact {
    private final String ID; 
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String ID, String firstName, String lastName, String phone, String address) {
        if (ID == null || ID.length() > 10) throw new IllegalArgumentException("Invalid ID");
        if (firstName == null || firstName.length() > 10) throw new IllegalArgumentException("Invalid firstName");
        if (lastName == null || lastName.length() > 10) throw new IllegalArgumentException("Invalid lastName");
        if (phone == null || phone.length() != 10) throw new IllegalArgumentException("Invalid phone");
        if (address == null || address.length() > 30) throw new IllegalArgumentException("Invalid address");

        this.ID = ID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.address = address;
    }

    public String getID() {
        return ID;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        if (firstName == null || firstName.length() > 10) throw new IllegalArgumentException("Invalid firstName");
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        if (lastName == null || lastName.length() > 10) throw new IllegalArgumentException("Invalid lastName");
        this.lastName = lastName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        if (phone == null || phone.length() != 10 || !phone.matches("\\d+")) throw new IllegalArgumentException("Invalid phone");
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        if (address == null || address.length() > 30) throw new IllegalArgumentException("Invalid address");
        this.address = address;
    }

    @Override
    public String toString() {
        return "ID: " + ID + ", Name: " + firstName + " " + lastName +
               ", Phone: " + phone + ", Address: " + address;
    }
}