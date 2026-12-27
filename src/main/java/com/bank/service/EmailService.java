package com.bank.service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

   
     JavaMailSender mailSender;
     
     public EmailService(JavaMailSender mailSender) {
    	 this.mailSender=mailSender;
     }

    public void sendRegistrationEmail(String email, String name) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);

        message.setSubject("Registration Successful - Finora Bank");

        message.setText(
            "Dear " + name + ",\n\n" +
            "Congratulations!\n\n" +
            "Your registration with Finora Bank has been completed successfully.\n\n" +
            "You can now log in to your account and enjoy our banking services.\n\n" +
            "Thank you for choosing Finora Bank.\n\n" +
            "Regards,\n" +
            "Finora Bank Team"
        );

        mailSender.send(message);
    }
}