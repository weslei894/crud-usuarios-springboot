package com.WesleiRamos.crud_usuarios.service;

import com.WesleiRamos.crud_usuarios.model.User;
import com.WesleiRamos.crud_usuarios.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> listarTodos() {
        return repository.findAll();
    }

    public User salvar(User user) {
        return repository.save(user);
    }
}