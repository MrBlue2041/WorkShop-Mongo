package com.mrblue.workshopmongo.resources;

import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.dto.UserDTO;
import com.mrblue.workshopmongo.services.UserService;
import com.mrblue.workshopmongo.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/users")
public class UserResource {

    @Autowired
    private UserService service;

    @GetMapping
    public ResponseEntity<List<UserDTO>> findAll(){
        List<User> list = new ArrayList<>();
        list = service.findAll();
        List<UserDTO> listdto;
        listdto = list.stream().map(x -> new UserDTO(x)).toList();
        return ResponseEntity.ok(listdto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<UserDTO> findByID(@PathVariable Integer id){
        Optional<User> user = service.findByID(id);
        if(user.isEmpty()){
            throw new ObjectNotFoundException("Objeto nao encontrado.");
        }
        return ResponseEntity.ok(new UserDTO(user.get()));
    }
}
