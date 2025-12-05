package com.example.bys;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class logint {
    @RequestMapping("/login")
    public String login(@RequestParam String code) {
        return code;
    }
}
