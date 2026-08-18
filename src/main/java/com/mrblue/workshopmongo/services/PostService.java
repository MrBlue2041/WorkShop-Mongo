package com.mrblue.workshopmongo.services;

import com.mrblue.workshopmongo.domain.Post;
import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.dto.UserDTO;
import com.mrblue.workshopmongo.repository.PostRepository;
import com.mrblue.workshopmongo.repository.UserRepository;
import com.mrblue.workshopmongo.services.exception.ObjectNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PostService {

    @Autowired
    private PostRepository repo;

    public Optional<Post> findByID(String id) {
        Optional<Post> post = repo.findById(id);
        if(post.isEmpty()){
            throw new ObjectNotFoundException("Objeto nao encontrado.");
        }
        return post;
    }

    public List<Post> findByTitle(String text){
        return repo.findByTitleContainingIgnoreCase(text);
    }

}
