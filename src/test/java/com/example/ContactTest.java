package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class ContactTest {

    @Test
    public void testContactCreationValid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        assertEquals("1", contact.getID());
        assertEquals("Chris", contact.getFirstName());
        assertEquals("Merced", contact.getLastName());
        assertEquals("8675309000", contact.getPhone());
        assertEquals("123 Broadway", contact.getAddress());
    }

    @Test
    public void testInvalidID() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Chris", "Merced", "8675309000", "123 Broadway");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Chris", "Merced", "8675309000", "123 Broadway");
        });
    }

    @Test
    public void testInvalidFirstName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", null, "Merced", "8675309000", "123 Broadway");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Christopher1234", "Merced", "8675309000", "123 Broadway");
        });
    }

    @Test
    public void testInvalidLastName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", null, "8675309000", "123 Broadway");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", "MercedWithaLongLastName", "8675309000", "123 Broadway");
        });
    }

    @Test
    public void testInvalidPhone() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", "Merced", null, "123 Broadway");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", "Merced", "12345", "123 Broadway");
        });
    }

    @Test
    public void testInvalidAddress() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", "Merced", "8675309000", null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("1", "Chris", "Merced", "8675309000", "This is the longest address in the world");
        });
    }

    @Test
    public void testSetFirstNameValid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        contact.setFirstName("John");
        assertEquals("John", contact.getFirstName());
    }

    @Test
    public void testSetFirstNameInvalid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setFirstName("LongestNameIntheWorld");
        });
    }

    @Test
    public void testSetLastNameValid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        contact.setLastName("Smith");
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    public void testSetLastNameInvalid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setLastName("MercedWithaLongestLastName");
        });
    }

    @Test
    public void testSetPhoneValid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        contact.setPhone("1234567890");
        assertEquals("1234567890", contact.getPhone());
    }

    @Test
    public void testSetPhoneInvalid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setPhone("123");
        });
    }

    @Test
    public void testSetAddressValid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        contact.setAddress("456 Oak Avenue");
        assertEquals("456 Oak Avenue", contact.getAddress());
    }

    @Test
    public void testSetAddressInvalid() {
        Contact contact = new Contact("1", "Chris", "Merced", "8675309000", "123 Broadway");
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress(null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            contact.setAddress("This is the longest address in the world");
        });
    }
}