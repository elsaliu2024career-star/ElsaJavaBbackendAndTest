package org.example.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/print")
public class PrintString {
    @GetMapping("/getAllUsers")
    public String getAllUsers() {
        return "hell world!";
    }
}
