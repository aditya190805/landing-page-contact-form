package com.example.landingpage.controller;

import com.example.landingpage.dto.ContactRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class ContactController {

    @PostMapping("/contact")
    public String receiveMessage(@RequestBody ContactRequest request) {

        System.out.println("Name : " + request.getName());
        System.out.println("Email : " + request.getEmail());
        System.out.println("Message : " + request.getMessage());

        return "Form Submitted Successfully";
    }
}