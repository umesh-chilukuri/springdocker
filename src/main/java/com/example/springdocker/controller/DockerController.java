package com.example.springdocker.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DockerController {

    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("message","hello from docker this is my second commit iam not building any jar file all things taken care by the jenkins");
        return "home";
    }


}
