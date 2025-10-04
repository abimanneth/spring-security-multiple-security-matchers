package com.example.springsecuritymultiplesecuritymatchers.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api/v1/public")
public class PublicController {

    @GetMapping(path="/welcome")
    public String welcome() {
        return "This is the welcome page for public.";
    }
}
