package com.example.practica.ServiceImpl;

import com.example.practica.Model.Post;
import com.example.practica.Repository.PostRepository;
import com.example.practica.Service.PostService;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class PostServiceImpl implements PostService {

    final PostRepository postRepository;

    public PostServiceImpl(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    @Override
    public Post create(Post post) {
        return postRepository.save(post);
    }

    @Override
    public Post update(Post post) {
        return postRepository.save(post);
    }

    @Override
    public Optional<Post> read(Long aLong) {
        return postRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        postRepository.deleteById(aLong);
    }

    @Override
    public Iterable<Post> readAll() {
        return postRepository.findAll();
    }
}
