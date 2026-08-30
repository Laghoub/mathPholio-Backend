package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendCredentials(String toEmail, String role, String nom, String matricule, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sls.school2008@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Vos identifiants de connexion - E-Scolaire");
        message.setText("Bonjour M./Mme " + nom + ",\n\n" +
                "Votre compte " + role + " a été créé avec succès.\n" +
                "Voici vos identifiants de connexion :\n" +
                "Matricule : " + matricule + "\n" +
                "Mot de passe provisoire : " + password + "\n\n" +
                "Cordialement,\nLa Direction.");

        mailSender.send(message);
    }
}
