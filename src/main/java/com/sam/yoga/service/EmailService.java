package com.sam.yoga.service;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

@Service
@RequiredArgsConstructor
@EnableAsync
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;
    private final ThreadPoolTaskScheduler taskScheduler;

    @Value("${spring.mail.username}")
    private String email;

    @Async
    public void sendSimpleEmail(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(email);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
        } catch (Exception e) {
            log.error("Ошибка отправки письма на почту {}", to, e);
        }
    }

    @Async("tasksExecutor")
    public void sendSimpleEmails(String to, String subject, String text) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(email);
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            mailSender.send(message);
        } catch (Exception e) {
            log.error("Ошибка при отправке письма на почту {}. Ошибка: {} ", to, e.getMessage());
        }
    }

    @Async("tasksExecutorScheduler")
    public void sendSimpleEmailByDataTime(String to, String subject, String text, LocalDateTime sentByTime) {
        Date date = Date.from(sentByTime.atZone(ZoneId.systemDefault()).toInstant());
        Runnable task = () -> {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(email);
                message.setTo(to);
                message.setSubject(subject);
                message.setText(text);
                mailSender.send(message);
                log.info("Письмо успешно отправлено на {} в {}", to, date);
            } catch (Exception e) {
                log.error("Ошибка при отправке письма на почту {}. Ошибка: {}", to, e.getMessage());
            }
        };
        taskScheduler.schedule(task, date);
        log.info("Письмо на {} запланировано на время {}", to, date);
    }

    @Async("tasksExecutorScheduler")
    public void sendBulkEmailsByDateTime(List<String> recipients, String subject, String text, LocalDateTime sentByTime) {
        if (recipients == null || recipients.isEmpty()) {
            log.warn("Получен пустой список получателей");
            return;
        }
        Date scheduledDate = Date.from(sentByTime.atZone(ZoneId.systemDefault()).toInstant());
        var successCount = new AtomicInteger(0);
        var templateMessage = new SimpleMailMessage();
        templateMessage.setFrom(email);
        templateMessage.setSubject(subject);
        templateMessage.setText(text);
        recipients.forEach(to -> {
            Runnable emailTask = () -> {
                try {
                    var message = new SimpleMailMessage(templateMessage);
                    message.setTo(to);
                    mailSender.send(message);
                    successCount.incrementAndGet();
                    log.debug("Отправлено письмо на {}", to);
                } catch (Exception e) {
                    log.error("Ошибка отправки на {}: {}", to, e.getMessage());
                }
            };

            taskScheduler.schedule(emailTask, scheduledDate);
        });

        log.info("Запланировано {} писем на {}", recipients.size(), scheduledDate);
    }


    public void sendEmails(List<String> recipients, String subject, String text) {
        for (String to : recipients) {
            sendSimpleEmails(to, subject, text);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                log.error("Ошибка в задержке {}",e.getMessage());
            }
        }
    }


    public void sendHtmlEmail(String to, String subject, String templateName, Map<String, Object> variables) {
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            Context context = new Context();
            context.setVariables(variables);

            String htmlContent = templateEngine.process(templateName, context);

            helper.setFrom(email);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // true = HTML

            mailSender.send(message);
        } catch (Exception e) {
            log.error("Ошибка отправки письма", e);
        }
    }
}
