package org.example.mailingapp.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.mailingapp.dtos.MailDto;
import org.example.mailingapp.utilities.EmailUtility;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class MailingServiceImpl implements MailingService{
    private EmailUtility emailUtility;
    private ObjectMapper objectMapper;

    public MailingServiceImpl(EmailUtility emailUtility, ObjectMapper objectMapper) {
        this.emailUtility = emailUtility;
        this.objectMapper = objectMapper;
    }

    @Override
    public Boolean sendMail(MailDto data) {
        try{
            emailUtility.sendEmail(data.getToEmail(), data.getSubject(), data.getBody());
        }
        catch (Exception e){
            e.printStackTrace();
            return false;
        }
        return true;
    }
    
    @Override
    @KafkaListener(topics = "welcomeMail", groupId = "mailing-app")
    public void sendMailConsumer(String payload) {
        try {
            MailDto data = objectMapper.readValue(payload, MailDto.class);
            sendMail(data);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
