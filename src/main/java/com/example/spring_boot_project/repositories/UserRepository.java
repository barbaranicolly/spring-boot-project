package com.example.spring_boot_project.repositories;

import com.example.spring_boot_project.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
