package com.vitrana.controller;

import com.vitrana.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class TestController {

    @Autowired
    private TestService testService;

    @GetMapping("/{userId}/name")
    public ResponseEntity<String> getUserName(@PathVariable Integer userId) {
        String userName = testService.getUserNameById(userId);
        if (userName == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userName);
    }
}
