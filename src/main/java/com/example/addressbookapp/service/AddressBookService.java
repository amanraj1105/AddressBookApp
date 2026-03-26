package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.exception.AddressBookNotFoundException;
import com.example.addressbookapp.model.AddressBook;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Slf4j
@Service
public class AddressBookService {

    private final List<AddressBook> list = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    // GET ALL
    public List<AddressBook> getAll() {
        log.info("Fetching all address book entries");
        return list;
    }

    // GET BY ID
    public AddressBook getById(Long id) {
        log.info("Fetching address book entry with id: {}", id);

        return list.stream()
                .filter(obj -> obj.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> {
                    log.error("No address book entry found with id: {}", id);
                    return new AddressBookNotFoundException(id);
                });
    }

    // CREATE
    public AddressBook create(AddressBookDTO dto) {
        log.info("Creating new address book entry with name: {}", dto.getName());

        AddressBook obj = new AddressBook(
                counter.getAndIncrement(),
                dto.getName(),
                dto.getPhone()
        );

        list.add(obj);

        log.debug("Created object: {}", obj);
        return obj;
    }

    // UPDATE
    public AddressBook update(Long id, AddressBookDTO dto) {
        log.info("Updating address book entry with id: {}", id);

        AddressBook obj = getById(id); // will throw exception if not found

        obj.setName(dto.getName());
        obj.setPhone(dto.getPhone());

        log.debug("Updated object: {}", obj);
        return obj;
    }

    // DELETE
    public void delete(Long id) {
        log.info("Deleting address book entry with id: {}", id);

        AddressBook obj = getById(id); // will throw exception if not found

        list.remove(obj);

        log.debug("Deleted object with id: {}", id);
    }
}