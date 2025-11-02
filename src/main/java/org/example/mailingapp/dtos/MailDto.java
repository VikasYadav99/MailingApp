package org.example.mailingapp.dtos;

import lombok.Data;

@Data
public class MailDto {
    private String toEmail;
    private String subject;
    private String body;
}
