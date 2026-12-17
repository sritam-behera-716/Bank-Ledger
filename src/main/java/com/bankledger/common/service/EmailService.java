package com.bankledger.common.service;

import com.bankledger.common.exception.EmailSendingException;
import com.google.auth.oauth2.AccessToken;
import com.google.auth.oauth2.UserCredentials;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final UserCredentials credentials;
    private final SpringTemplateEngine templateEngine;

    @Value("${app.mail.username}")
    private String senderEmail;

    // Private reusable email-sending method
    private void sendEmail(String to, String subject, String text, String html) throws IOException, MessagingException, MailException {

        // 1. Obtain OAuth2 access token
        credentials.refreshIfExpired();

        AccessToken token = credentials.getAccessToken();
        String accessToken = token != null ? token.getTokenValue() : null;

        // 2. Configure Gmail SMTP
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
        mailSender.setUsername(senderEmail);
        mailSender.setPassword(accessToken);

        Properties props = mailSender.getJavaMailProperties();

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.auth.mechanisms", "XOAUTH2");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.starttls.required", "true");
        props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

        props.put("mail.smtp.auth.login.disable", "true");
        props.put("mail.smtp.auth.plain.disable", "true");

        // 3. Prepare email
        MimeMessage message = mailSender.createMimeMessage();

        MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());

        helper.setFrom(senderEmail);
        helper.setTo(to);
        helper.setSubject(subject);

        if (html != null && !html.isBlank()) {
            helper.setText(text == null ? "" : text, html);
        } else {
            helper.setText(text == null ? "" : text);
        }

        // 4. Send email
        mailSender.send(message);
    }


    // Public email verification method
    public void sendEmailVerificationMail(String email, String username, String otp) {
        try {
            // 1. Prepare Thymeleaf context
            Context context = new Context();

            context.setVariable("username", username);
            context.setVariable("otp", otp);
            context.setVariable("expiryMinutes", 5);

            // 2. Render HTML template
            String htmlContent = templateEngine.process("otp-verification", context);

            // 3. Send verification email
            sendEmail(email, "Verify Your Email - Bank Ledger", "Hello " + username + ", your verification OTP is: " + otp + ". It expires in 5 minutes.", htmlContent);
        } catch (IOException | MessagingException | MailException e) {
            throw new EmailSendingException("Failed to send verification email");
        }
    }
}
