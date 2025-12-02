package com.example.springdocker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DockerController {

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("message","hello from docker");
        return "home";
    }


}
