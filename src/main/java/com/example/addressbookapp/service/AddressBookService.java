package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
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

        AddressBook result = list.stream()
                .filter(obj -> obj.getId().equals(id))
                .findFirst()
                .orElse(null);

        if (result == null) {
            log.warn("No address book entry found with id: {}", id);
        }

        return result;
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

        AddressBook obj = getById(id);

        if (obj != null) {
            obj.setName(dto.getName());
            obj.setPhone(dto.getPhone());

            log.debug("Updated object: {}", obj);
        } else {
            log.warn("Cannot update, no entry found with id: {}", id);
        }

        return obj;
    }

    // DELETE
    public boolean delete(Long id) {
        log.info("Deleting address book entry with id: {}", id);

        AddressBook obj = getById(id);

        if (obj != null) {
            list.remove(obj);
            log.debug("Deleted object with id: {}", id);
            return true;
        }

        log.error("Delete failed, no entry found with id: {}", id);
        return false;
    }
}