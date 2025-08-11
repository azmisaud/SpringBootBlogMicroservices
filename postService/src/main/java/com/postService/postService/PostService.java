package com.postService.postService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class PostService {

    @Autowired
    private PostRepository postRepository;

    private final RestTemplate restTemplate = new RestTemplate();

    public Post createPost(Post post) {
        String userServiceUrl = "http://localhost:8081/api/users/" + post.getAuthorId();
        try {
            restTemplate.getForObject(userServiceUrl, String.class);
            return postRepository.save(post);
        } catch (HttpClientErrorException.NotFound e){
            throw new RuntimeException("Author not found with ID: " + post.getAuthorId());
        }
    }

    public Optional<Post> getPostById(Long id) {
        return postRepository.findById(id);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

}
