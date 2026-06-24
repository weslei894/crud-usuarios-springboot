package com.WesleiRamos.crud_usuarios.controller;

import com.WesleiRamos.crud_usuarios.model.User;
import com.WesleiRamos.crud_usuarios.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @GetMapping
    public List<User> listar() {
        return service.listarTodos();
    }

    @PostMapping
    public User salvar(@RequestBody User user) {
        return service.salvar(user);
    }
}