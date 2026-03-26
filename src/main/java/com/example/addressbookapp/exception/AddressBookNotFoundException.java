package com.example.addressbookapp.exception;

public class AddressBookNotFoundException extends RuntimeException {

    public AddressBookNotFoundException(Long id) {
        super("Address Book entry not found with id: " + id);
    }
}