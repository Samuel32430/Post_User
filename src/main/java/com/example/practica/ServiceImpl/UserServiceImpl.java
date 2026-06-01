package com.example.practica.ServiceImpl;

import com.example.practica.Model.User;
import com.example.practica.Repository.UserRepository;
import com.example.practica.Service.UserService;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class UserServiceImpl implements UserService {

    final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User create(User user) {
        return userRepository.save(user);
    }

    @Override
    public User update(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<User> read(Long aLong) {
        return userRepository.findById(aLong);
    }

    @Override
    public void delete(Long aLong) {
        userRepository.deleteById(aLong);
    }

    @Override
    public Iterable<User> readAll() {
        return userRepository.findAll();
    }
}
