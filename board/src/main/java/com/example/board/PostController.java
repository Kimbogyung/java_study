package com.example.board;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;


import java.util.List;

@RestController
public class PostController {
    private final PostRepository postRepository;
    public PostController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }
    @PostMapping("/posts")
    public Post create(@RequestBody Post post) {
        return postRepository.save(post);
    }
    @GetMapping("/posts")
    public List<Post> findAll() {
        return postRepository.findAll();
    }

    @GetMapping("/posts/{id}")
    public Post findById(@PathVariable Long id) {
        return postRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PutMapping("/posts/{id}")
    public Post update(@PathVariable Long id, @RequestBody Post request) {
        Post post = postRepository.findById(id).orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND));
        post.update(request.getTitle(), request.getContent());
        return postRepository.save(post);
    }

    @DeleteMapping("/posts/{id}")
    public void delete(@PathVariable Long id) {
        postRepository.deleteById(id);
    }
}
