package com.softmelon.sofy.service;

import java.util.Locale;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;

@Service
public class EmailService2 {
    
    private static TemplateEngine templateEngine;
    private static Context context;
    private JavaMailSender jMailSender;

    @Autowired
    public void setEmailSender(JavaMailSender jMailSender) {
        this.jMailSender = jMailSender;
    }

    public void prepareAndSendEmail(String mailTo, String surname, String pasString, String message) throws MessagingException {
        String htmlTemplate = "templates/passwordConfirmationEmail";
        initializeTemplateEngine();

        context.setVariable("sender", "Thymeleaf Email");
        context.setVariable("mailTo", mailTo);
        context.setVariable("surname", surname);
        context.setVariable("password", pasString);
        context.setVariable("message", message);
        context.setVariable("Logo", "/static/assets/LeLogo.png");

        String htmlBody = templateEngine.process(htmlTemplate, context);
        sendEmail(mailTo, "Password Communication", htmlBody);
    }

    private void sendEmail(String To, String subject, String body) throws MessagingException {
        MimeMessage message = jMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        ClassPathResource Logo = new ClassPathResource("/static/assets/LeLogo.png");

        helper.setTo(To);
        helper.setSubject(subject);
        helper.setText(body, true);
        helper.addInline("Logo", Logo, "image/png");

        jMailSender.send(message);
    }

    private static void initializeTemplateEngine(){
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setTemplateMode(TemplateMode.HTML);
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");
        templateEngine = new TemplateEngine();
        templateEngine.setTemplateResolver(resolver);
        context = new Context(Locale.US);
    }
}
