package com.example.PTUD_J2EE_ngay2_2.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "redirect:/books";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}
