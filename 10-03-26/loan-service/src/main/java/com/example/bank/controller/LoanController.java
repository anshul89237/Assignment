package com.example.bank.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class LoanController {

    @Value("${server.port}")
    private String port;

    @GetMapping("/loan")
    public String loan() {
        return "Loan Service is called from port : " + port;
    }
}