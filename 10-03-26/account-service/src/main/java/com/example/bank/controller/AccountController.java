package com.example.bank.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AccountController {
    @GetMapping("/account")
    public String account() {
        return "Account Service is called";
    }
}