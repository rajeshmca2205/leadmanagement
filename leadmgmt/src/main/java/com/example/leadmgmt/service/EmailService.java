package com.example.leadmgmt.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.leadmgmt.model.ContactForm;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService {
	
	@Autowired
    private JavaMailSender mailSender;

	public void sendFormSubmissionMailWithAcceptButton(
            String toEmail,
            ContactForm form) {

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper =
                    new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom("rajeshsm2205@gmail.com");
            helper.setTo(toEmail);
            helper.setSubject("New Form Submission - Action Required");

           // String acceptUrl =
            //        "http://localhost:8080/accept-form?id=" + form.getId();
            
            String acceptUrl =
            	    "http://localhost:8080/accept-form" +
            	    "?name=" + URLEncoder.encode(form.getName(), StandardCharsets.UTF_8) +
            	    "&email=" + URLEncoder.encode(form.getEmail(), StandardCharsets.UTF_8) +
            	    "&phone=" + URLEncoder.encode(form.getPhone(), StandardCharsets.UTF_8) +
            	    "&category=" + URLEncoder.encode(form.getCategory(), StandardCharsets.UTF_8) +
            	    "&notes=" + URLEncoder.encode(form.getNotes(), StandardCharsets.UTF_8);


            String htmlContent =
                    "<html>" +
                    "<body style='font-family:Arial,sans-serif;'>" +
                    "<h2>New Form Submission</h2>" +
                    "<p><b>Name:</b> " + form.getName() + "</p>" +
                    "<p><b>Phone:</b> " + form.getPhone() + "</p>" +
                    "<p><b>Category:</b> " + form.getCategory() + "</p>" +
                    "<p><b>Notes:</b> " + form.getNotes() + "</p>" +
                    "<br/>" +
                    "<a href='" + acceptUrl + "' " +
                    "style='padding:12px 20px;" +
                    "background-color:#28a745;" +
                    "color:white;" +
                    "text-decoration:none;" +
                    "border-radius:5px;" +
                    "font-weight:bold;'>" +
                    "✅ Accept" +
                    "</a>" +
                    "<br/><br/>" +
                    "<p>If button does not work, use this link:</p>" +
                    "<p>" + acceptUrl + "</p>" +
                    "</body>" +
                    "</html>";

            helper.setText(htmlContent, true);

            mailSender.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }

}
