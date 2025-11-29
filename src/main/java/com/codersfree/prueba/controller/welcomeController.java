package com.codersfree.prueba.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class welcomeController {
    @GetMapping("/welcome")
    public String welcome() {
        return "mundo";
    }

     @GetMapping
    public String cursos() {
        return "hello";
    }
}
