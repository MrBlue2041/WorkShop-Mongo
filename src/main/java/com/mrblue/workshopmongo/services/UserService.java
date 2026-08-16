package com.mrblue.workshopmongo.services;

import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.dto.UserDTO;
import com.mrblue.workshopmongo.repository.UserRepository;
import com.mrblue.workshopmongo.services.exception.ObjectNotFoundException;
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

    public Optional<User> findByID(String id) {
        Optional<User> user = repo.findById(id);
        if(user.isEmpty()){
            throw new ObjectNotFoundException("Objeto nao encontrado.");
        }
        return user;
    }

    public User insert(User obj){
        return repo.insert(obj);
    }

    public void delete(String id){
        findByID(id);
        repo.deleteById(id);
    }

    public User fromDTO(UserDTO obj){
        return new User(obj.getId(), obj.getName(), obj.getEmail());
    }

    public User update(String id, User obj) {
        User newObj = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        updateData(newObj, obj);

        return repo.save(newObj);
    }

    public void updateData(User newObj, User obj){
        newObj.setName(obj.getName());
        newObj.setEmail(obj.getEmail());
    }
}
