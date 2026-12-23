package com.example.spring_boot_project.config;

import com.example.spring_boot_project.entities.User;
import com.example.spring_boot_project.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        User u1 = new User(null, "Maria Brown", "maria@gmail.com", "99889", "12345");
        User u2 = new User(null, "Alex Green", "alex@gmail.com", "979797", "156897");

        userRepository.saveAll(Arrays.asList(u1, u2));
    }
}
