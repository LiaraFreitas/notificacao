package com.javanauta.notificacao.business;

import com.javanauta.notificacao.business.dto.TaskDTO;
import com.javanauta.notificacao.infrastructure.exceptions.EmailException;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender javaMailSender;
    private final TemplateEngine templateEngine;

    @Value("${envio.email.remetente}")
    public String senderEmail;

    @Value("${envio.email.nomeRemetente}")
    private String senderName;

    public void sendEmail(TaskDTO task) {
        try {
            MimeMessage message = javaMailSender.createMimeMessage();
            MimeMessageHelper mimeMessageHelper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());

            mimeMessageHelper.setFrom(new InternetAddress(senderEmail, senderName));
            mimeMessageHelper.setTo(InternetAddress.parse(task.getUserEmail()));
            mimeMessageHelper.setSubject("Notificação de Tarefa");

            Context context = new Context();
            context.setVariable("nomeTarefa", task.getTaskName());
            context.setVariable("dataEvento", task.getEventAt());
            context.setVariable("descricao", task.getDescription());
            String template = templateEngine.process("notificacao", context);
            mimeMessageHelper.setText(template, true);
            javaMailSender.send(message);

        }catch(MessagingException | UnsupportedEncodingException e ) {
            throw new EmailException("Erro ao enviar o email " , e.getCause());
        }
    }

}
