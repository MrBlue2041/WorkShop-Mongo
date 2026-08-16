package com.mrblue.workshopmongo.services;

import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public List<User> findAll(){
        return repo.findAll();
    }

    public Optional<User> findByID(Integer id){
        return repo.findById(id);
    }
}
