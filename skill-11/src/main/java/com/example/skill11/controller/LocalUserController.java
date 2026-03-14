package com.example.skill11.controller;

import com.example.skill11.model.User;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/local-users")
public class LocalUserController {

    @GetMapping
    public List<User> getUsers() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        ClassPathResource resource = new ClassPathResource("static/users.json");
        return mapper.readValue(resource.getInputStream(), new TypeReference<List<User>>() {});
    }
}

