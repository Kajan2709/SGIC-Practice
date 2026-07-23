package com.sgic.sample.controllers;

import com.sgic.sample.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

@RestController
@RequestMapping("/hello")

public class FirstRestExample {
    @GetMapping("/first")
    public ResponseEntity<Object> first() {
        return ResponseEntity.ok("It's worked");
    }

    @GetMapping("/hash")
    public  Map<Object , Object> hash() {
        Map<Object , Object> map = new HashMap<>();
        map.put("hello", "world");
        map.put(1, "world");
        map.put("hello2", "world");
        map.put("2", "world");

        return map;
    }

    @GetMapping("/hash2")
    public  HashSet<Object> hashset() {
        HashSet<Object> map = new HashSet<>();
        map.add("hello");
        map.add(1);
        map.add("hello2");
        map.add("2");

        return map;
    }

}

