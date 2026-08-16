package com.mrblue.workshopmongo.config;

import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.util.Arrays;

@Configuration
public class Instantiation implements CommandLineRunner {
    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private UserRepository repository;

    @Override
    public void run(String... args) throws Exception {

        System.out.println("DATABASE: " + mongoTemplate.getDb().getName());

        repository.deleteAll();

        User maria = new User(null, "maria", "maria@gmail.com");
        User jose = new User(null, "jose", "jose@gmail.com");
        User tiao = new User(null, "tiao", "tiao@gmail.com");

        repository.saveAll(Arrays.asList(maria, jose, tiao));
    }
}
