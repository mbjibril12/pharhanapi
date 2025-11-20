package com.software.pharhanapi.auth;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/auth")
public class AuthController {

    private final AuthRepository repo;

    public AuthController(AuthRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<student> students() {
        return repo.findAll();
    }

    @PostMapping("/signup")
    public student signup(@RequestBody student std) {
        return repo.save(std);
    }

    @PostMapping("/logout")
    public String logout() {
        return "Logout successful";
    }
}
