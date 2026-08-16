package com.mrblue.workshopmongo.resources;

import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.dto.UserDTO;
import com.mrblue.workshopmongo.services.UserService;
import com.mrblue.workshopmongo.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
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

    @PostMapping()
    public ResponseEntity<Void> insert(@RequestBody UserDTO obj){
        User user = service.fromDTO(obj);
        service.insert(user);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).build();
    }
}
