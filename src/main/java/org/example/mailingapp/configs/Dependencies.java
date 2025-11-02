package org.example.mailingapp.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import javax.mail.Session;
import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;
import java.util.Properties;

@Component
public class Dependencies {

    @Bean
    public Session getSession(){
        Properties props = new Properties();
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Authenticator auth = new Authenticator() {
            protected PasswordAuthentication getPasswordAuthentication(){
                return new PasswordAuthentication("vikas3.1415926@gmail.com", "nocssbrxapbaiomq");
            }
        };

        return Session.getInstance(props, auth);
    }
}
