package org.example.mailingapp.services;

import org.example.mailingapp.dtos.MailDto;
import org.example.mailingapp.utilities.EmailUtility;
import org.springframework.stereotype.Service;

@Service
public class MailingServiceImpl implements MailingService{
    private EmailUtility emailUtility;

    public MailingServiceImpl(EmailUtility emailUtility) {
        this.emailUtility = emailUtility;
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


}
