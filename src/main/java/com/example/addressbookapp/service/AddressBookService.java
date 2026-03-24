package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBook;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AddressBookService {

    private final List<AddressBook> list = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(1);

    // GET ALL
    public List<AddressBook> getAll() {
        return list;
    }

    // GET BY ID
    public AddressBook getById(Long id) {
        return list.stream()
                .filter(obj -> obj.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // CREATE
    public AddressBook create(AddressBookDTO dto) {
        AddressBook obj = new AddressBook(
                counter.getAndIncrement(),
                dto.getName(),
                dto.getPhone()
        );
        list.add(obj);
        return obj;
    }

    // UPDATE
    public AddressBook update(Long id, AddressBookDTO dto) {
        AddressBook obj = getById(id);
        if (obj != null) {
            obj.setName(dto.getName());
            obj.setPhone(dto.getPhone());
        }
        return obj;
    }

    // DELETE
    public boolean delete(Long id) {
        AddressBook obj = getById(id);
        if (obj != null) {
            list.remove(obj);
            return true;
        }
        return false;
    }
}