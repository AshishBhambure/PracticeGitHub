package com.example.Hibernate.controllers;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SayHelloController {
    @GetMapping("/hello")
    public String sayHello(){
        System.out.println("Hello");
        return "Hello";
    }
}
