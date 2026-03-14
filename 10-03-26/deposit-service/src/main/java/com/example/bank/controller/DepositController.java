package com.example.bank.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DepositController {
    @GetMapping("/deposit")
    public String deposit() {
        return "Deposit Service is called";
    }

}
