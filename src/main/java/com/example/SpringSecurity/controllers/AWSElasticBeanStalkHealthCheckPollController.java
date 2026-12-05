package com.example.SpringSecurity.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AWSElasticBeanStalkHealthCheckPollController {

    @GetMapping(path="/")
    public ResponseEntity<String> getAppHealthStatus(){
        return new ResponseEntity<>("ok", HttpStatus.OK);
    }
}
