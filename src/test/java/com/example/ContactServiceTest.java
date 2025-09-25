package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    private ContactService service;
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;


    @BeforeEach
    public void setup() {
        service = new ContactService();
        System.setOut(new PrintStream(outContent));

    }

    @Test
    public void testAddContact() {
        Contact contact = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact);
        assertEquals(contact, service.getContact("1"));
    }

    @Test
    public void testAddContactWithInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(new Contact("1", "Chris", "Merced", "12345", "123 Pine Street"));
        });
    }

    @Test
    public void testDeleteContact() {
        Contact contact = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact);
        service.deleteContact("1");
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("1");
        });
    }

    @Test
    public void testDeleteNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteContact("999");
        });
    }

    @Test
    public void testUpdateContact() {
        Contact contact = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact);
        service.updateContact("1", "John", "Doe", "9876543210", "456 Oak Avenue");

        Contact updatedContact = service.getContact("1");
        assertEquals("John", updatedContact.getFirstName());
        assertEquals("Doe", updatedContact.getLastName());
        assertEquals("9876543210", updatedContact.getPhone());
        assertEquals("456 Oak Avenue", updatedContact.getAddress());
    }

    @Test
    public void testUpdateContactFirstNameOnly() {
        Contact contact = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact);
        service.updateContact("1", "John", null, null, null);

        Contact updatedContact = service.getContact("1");
        assertEquals("John", updatedContact.getFirstName());
        assertEquals("Merced", updatedContact.getLastName()); // Ensure unchanged fields remain the same
        assertEquals("1234567890", updatedContact.getPhone());
        assertEquals("123 Pine Street", updatedContact.getAddress());
    }

    @Test
    public void testUpdateContactWithInvalidPhone() {
        Contact contact = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact);
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateContact("1", "John", null, "123", null); // Invalid phone
        });
    }

    @Test
    public void testGetNonExistentContact() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.getContact("999");
        });
    }

    @Test
    public void testContactIDUniqueness() {
        Contact contact1 = new Contact("1", "Chris", "Merced", "1234567890", "123 Pine Street");
        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            Contact contact2 = new Contact("1", "John", "Doe", "9876543210", "456 Oak Avenue");
            service.addContact(contact2);  
        });
    }

    @Test
    public void testAddContactWithNullFields() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(new Contact("1", null, "Merced", "1234567890", "123 Pine Street"));
        });
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(new Contact("1", "Chris", null, "1234567890", "123 Pine Street"));
        });
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(new Contact("1", "Chris", "Merced", null, "123 Pine Street"));
        });
        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(new Contact("1", "Chris", "Merced", "1234567890", null));
        });
    }

    @Test
    public void testPrintAllContacts() {
    Contact contact1 = new Contact("1", "Chris", "Merced", "8675309000", "123 Pine Street");
    Contact contact2 = new Contact("2", "John", "Doe", "9876543210", "456 Oak Avenue");
    
    service.addContact(contact1);
    service.addContact(contact2);
    
    service.printAllContacts();
    
    String expectedOutput = "ID: 1, Name: Chris Merced, Phone: 8675309000, Address: 123 Pine Street\n" +
                            "ID: 2, Name: John Doe, Phone: 9876543210, Address: 456 Oak Avenue\n";

    String actualOutput = outContent.toString();
    
    expectedOutput = expectedOutput.replaceAll("\\s+", " ").trim();
    actualOutput = actualOutput.replaceAll("\\s+", " ").trim();

    assertEquals(expectedOutput, actualOutput);
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }
}