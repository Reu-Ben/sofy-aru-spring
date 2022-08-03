package com.softmelon.sofy.email;

public interface EmailSender {
    void send(String to, String email, String subject);
}

