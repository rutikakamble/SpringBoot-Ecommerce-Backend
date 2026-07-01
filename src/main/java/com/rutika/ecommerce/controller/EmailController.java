package com.rutika.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rutika.ecommerce.service.EmailService;

@RestController
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/email/test")
    public String sendTestEmail(
            @RequestParam String to
    ) {

        emailService.sendEmail(
                to,
                "Ecommerce Project Test Email",
                "Congratulations! Email setup is working successfully."
        );

        return "Email sent successfully";
    }
}