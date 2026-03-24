package com.example.addressbookapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.addressbookapp.model.AddressBook;

public interface AddressBookRepository extends JpaRepository<AddressBook, Long> {
}