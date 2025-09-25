package com.example;

import java.util.ArrayList;

public class ContactService {
    private ArrayList<Contact> contactList = new ArrayList<>();

    public void addContact(Contact newContact) {
        // Check if the contact with the same ID already exists
        for (Contact contact : contactList) {
            if (contact.getID().equals(newContact.getID())) {
                throw new IllegalArgumentException("Contact with ID already exists");
            }
        }
        contactList.add(newContact);
    }

    public void deleteContact(String contactID) {
        // Find and remove the contact with the specified ID
        Contact toRemove = null;
        for (Contact contact : contactList) {
            if (contact.getID().equals(contactID)) {
                toRemove = contact;
                break;
            }
        }
        if (toRemove != null) {
            contactList.remove(toRemove);
        } else {
            throw new IllegalArgumentException("Contact with ID not found");
        }
    }

    public void updateContact(String contactID, String firstName, String lastName, String phone, String address) {
        // Find the contact and update the fields
        for (Contact contact : contactList) {
            if (contact.getID().equals(contactID)) {
                if (firstName != null) contact.setFirstName(firstName);
                if (lastName != null) contact.setLastName(lastName);
                if (phone != null) contact.setPhone(phone);
                if (address != null) contact.setAddress(address);
                return;
            }
        }
        throw new IllegalArgumentException("Contact with ID not found");
    }

    public Contact getContact(String contactID) {
        // Find and return the contact with the specified ID
        for (Contact contact : contactList) {
            if (contact.getID().equals(contactID)) {
                return contact;
            }
        }
        throw new IllegalArgumentException("Contact with ID not found");
    }

    public void printAllContacts() {
        // Print all contacts
        for (Contact contact : contactList) {
            System.out.println(contact);
        }
    }


    public static void main(String[] args) {
        
    }
}