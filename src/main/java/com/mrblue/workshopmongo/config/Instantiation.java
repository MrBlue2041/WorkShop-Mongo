package com.mrblue.workshopmongo.config;

import com.mrblue.workshopmongo.domain.Post;
import com.mrblue.workshopmongo.domain.User;
import com.mrblue.workshopmongo.dto.AuthorDTO;
import com.mrblue.workshopmongo.dto.CommentDTO;
import com.mrblue.workshopmongo.repository.PostRepository;
import com.mrblue.workshopmongo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.TimeZone;

@Configuration
public class Instantiation implements CommandLineRunner {
    @Autowired
    private MongoTemplate mongoTemplate;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public void run(String... args) throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setTimeZone(TimeZone.getTimeZone("GMT"));

        System.out.println("DATABASE: " + mongoTemplate.getDb().getName());

        userRepository.deleteAll();
        postRepository.deleteAll();

        User maria = new User(null, "maria", "maria@gmail.com");
        User jose = new User(null, "jose", "jose@gmail.com");
        User tiao = new User(null, "tiao", "tiao@gmail.com");

        userRepository.saveAll(Arrays.asList(maria, jose, tiao));

        Post post1 = new Post(null, sdf.parse("21/03/2018"), "Partiu viagem!", "Vou viajar para São Paulo. Abraços!", new AuthorDTO(maria));
        Post post2 = new Post(null, sdf.parse("23/03/2018"), "Bom dia", "Acordei feliz hoje!", new AuthorDTO(maria));

        CommentDTO comment1 = new CommentDTO("Boa viagem mano!", sdf.parse("21/03/2018"), new AuthorDTO(jose));
        CommentDTO comment2 = new CommentDTO("Aproveite!", sdf.parse("22/03/2018"), new AuthorDTO(tiao));
        CommentDTO comment3 = new CommentDTO("Tenha um otimo dia!", sdf.parse("23/03/2018"), new AuthorDTO(jose));

        post1.getComments().addAll(Arrays.asList(comment1, comment2));
        post2.getComments().add(comment3);

        postRepository.saveAll(Arrays.asList(post1, post2));

        maria.getPosts().addAll(Arrays.asList(post1, post2));
        userRepository.save(maria);
    }
}
