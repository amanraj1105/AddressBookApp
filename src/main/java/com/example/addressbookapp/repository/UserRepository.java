package com.example.addressbookapp.repository;
import com.example.addressbookapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
