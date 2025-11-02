package org.example.mailingapp.services;

import org.example.mailingapp.dtos.MailDto;

public interface MailingService {
    Boolean sendMail(MailDto data);
    void sendMailConsumer(String payload);
}
