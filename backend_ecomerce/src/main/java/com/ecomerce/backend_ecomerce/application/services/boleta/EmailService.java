package com.ecomerce.backend_ecomerce.application.services.boleta;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarBoleta(String destino, String asunto, String cuerpoHtml,
                             byte[] pdf, String nombreArchivo) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");
            helper.setTo(destino);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);
            helper.addAttachment(nombreArchivo, new org.springframework.core.io.ByteArrayResource(pdf));
            mailSender.send(mensaje);
        } catch (Exception e) {
            System.err.println("Error al enviar correo a " + destino + ": " + e.getMessage());
        }
    }

    public void enviarCorreoHtml(String destino, String asunto, String cuerpoHtml) {
        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true, "UTF-8");
            helper.setTo(destino);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);
            mailSender.send(mensaje);
        } catch (Exception e) {
            System.err.println("Error al enviar correo a " + destino + ": " + e.getMessage());
        }
    }
}
