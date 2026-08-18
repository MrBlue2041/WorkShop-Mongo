package com.mrblue.workshopmongo.repository;

import com.mrblue.workshopmongo.domain.Post;
import com.mrblue.workshopmongo.domain.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PostRepository extends MongoRepository<Post, String> {
    List<Post> findByTitleContainingIgnoreCase(String text);
}
