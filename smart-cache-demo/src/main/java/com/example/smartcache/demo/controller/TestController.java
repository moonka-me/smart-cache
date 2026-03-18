package com.example.smartcache.demo.controller;

import com.example.smartcache.demo.dto.User;
import com.example.smartcache.demo.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Autowired
    private TestService testService;
    @GetMapping("/test")
    public String test(@RequestParam("id") Long id){
        return testService.getData(id);
    }
    @GetMapping("/user")
    public User test2(@RequestParam("id") Long id){
        return testService.getUser(id);
    }
}
