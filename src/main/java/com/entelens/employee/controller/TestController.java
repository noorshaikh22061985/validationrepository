package com.entelens.employee.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.entelens.employee.entity.Employee;

import jakarta.validation.Valid;

@RestController
public class TestController {

    @PostMapping("/test")
    public String test(@Valid @RequestBody Employee e) {
        return "OK";
    }
}
