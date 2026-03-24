package com.example.addressbookapp.service;

import com.example.addressbookapp.dto.AddressBookDTO;
import com.example.addressbookapp.model.AddressBook;
import com.example.addressbookapp.repository.AddressBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressBookService {

    private final AddressBookRepository repo;

    public AddressBookService(AddressBookRepository repo) {
        this.repo = repo;
    }

    public List<AddressBook> getAll() {
        return repo.findAll();
    }

    public AddressBook getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public AddressBook create(AddressBookDTO dto) {
        AddressBook obj = new AddressBook(dto.getName(), dto.getPhone());
        return repo.save(obj);
    }

    public AddressBook update(Long id, AddressBookDTO dto) {
        AddressBook obj = repo.findById(id).orElse(null);
        if (obj != null) {
            obj.setName(dto.getName());
            obj.setPhone(dto.getPhone());
            return repo.save(obj);
        }
        return null;
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }
}