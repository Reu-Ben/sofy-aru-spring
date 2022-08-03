package com.softmelon.sofy.service;

import com.softmelon.sofy.email.EmailSender;
import com.softmelon.sofy.exceptions.EmailServiceException;
import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import java.io.UnsupportedEncodingException;

@Service
@AllArgsConstructor
@Setter
@Slf4j
public class EmailService implements EmailSender {
    private final JavaMailSender mailSender;

    @Override
    @Async
    public void send(String to, String emailBody, String subject) {
        try {
            var mimeMessage = mailSender.createMimeMessage();
            var helper = new MimeMessageHelper(mimeMessage, "utf-8");
            helper.setText(emailBody, true);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setFrom("noreply@sofycompany.com", "CRM Support");
            mailSender.send(mimeMessage);
        } catch (MessagingException ex) {
            log.error("failed to send emailBody", ex);
            throw new EmailServiceException();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }
}
