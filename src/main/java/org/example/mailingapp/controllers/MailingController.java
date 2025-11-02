package org.example.mailingapp.controllers;

import org.example.mailingapp.dtos.MailDto;
import org.example.mailingapp.services.MailingService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mail")
public class MailingController {
    private MailingService mailingService;

    public MailingController(MailingService mailingService) {
        this.mailingService = mailingService;
    }

    @PostMapping
    public boolean sendMail(@RequestBody MailDto data){
        return mailingService.sendMail(data);
    }
}
