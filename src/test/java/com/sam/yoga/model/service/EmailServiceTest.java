package com.sam.yoga.model.service;//package com.sam.yoga.model.service;
//
//import com.sam.yoga.TestAsyncConfig;
//import jakarta.mail.internet.MimeMessage;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.ArgumentCaptor;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.context.annotation.Import;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.scheduling.annotation.EnableAsync;
//import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
//import org.springframework.test.util.ReflectionTestUtils;
//import org.thymeleaf.TemplateEngine;
//import org.thymeleaf.context.Context;
//
//import java.time.LocalDateTime;
//import java.time.ZoneId;
//import java.util.Collections;
//import java.util.Date;
//import java.util.List;
//import java.util.Map;
//import java.util.concurrent.TimeUnit;
//
//import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//import static org.testcontainers.shaded.org.awaitility.Awaitility.await;
//
//@ExtendWith(MockitoExtension.class)
//@EnableAsync
//@Import({TestAsyncConfig.class})
//class EmailServiceTest {
//
//    @Mock
//    private JavaMailSender mailSender; // Мок отправщика писем
//
//    @Mock
//    private TemplateEngine templateEngine; // Мок движка шаблонов
//
//    @InjectMocks
//    private EmailService emailService; // Тестируемый сервис
//
////    @Qualifier("tasksExecutorScheduler")
////    private ThreadPoolTaskScheduler taskScheduler;
//
//    @Mock
//    private ThreadPoolTaskScheduler taskScheduler; // Мокируем scheduler
//
//    private final String testFromEmail = "test@example.com";
//    private final String testToEmail = "recipient@example.com";
//    private final String subject = "Test Subject";
//    private final String text = "Test Message";
//    private final List<String> emails = List.of("one@test.com", "two@test.com");
//    private final LocalDateTime date = LocalDateTime.now().plusSeconds(2);
//
//    @Test
//    void sendSimpleEmails_ShouldUseTasksExecutor() throws Exception {
//        //импортировал тест конфиг с потоками
//        emailService.sendSimpleEmails(testToEmail, subject, text);
//        await().atMost(1, TimeUnit.SECONDS).untilAsserted(() -> {
//            verify(mailSender).send(any(SimpleMailMessage.class));
//        });
//    }
//
//    @Test
//    void sendEmails_ShouldSendToAllRecipients() throws Exception {
//        emailService.sendEmails(emails, subject, text);
//        await().atMost(2, TimeUnit.SECONDS).untilAsserted(() -> {
//            verify(mailSender, times(2)).send(any(SimpleMailMessage.class));
//        });
//    }
//
//    @Test
//    void sendSimpleEmailByDataTime_ShouldUseTasksExecutorScheduler() throws Exception {
//        emailService.sendSimpleEmailByDataTime(testToEmail, subject, text, date);
//        ArgumentCaptor<Runnable> taskCaptor = ArgumentCaptor.forClass(Runnable.class);
//        ArgumentCaptor<Date> dateCaptor = ArgumentCaptor.forClass(Date.class);
//        verify(taskScheduler).schedule(taskCaptor.capture(), dateCaptor.capture());
//        assertThat(dateCaptor.getValue())
//                .isCloseTo(Date.from(date.atZone(ZoneId.systemDefault()).toInstant()), 1000);
//        taskCaptor.getValue().run();
//        verify(mailSender).send(any(SimpleMailMessage.class));
//    }
//
//    @Test
//    void sendBulkEmailsByDateTime_ShouldScheduleAllEmails() {
//        emailService.sendBulkEmailsByDateTime(emails, subject, text, date);
//        verify(taskScheduler, times(2)).schedule(any(Runnable.class), any(Date.class));
//    }
//
//    @Test
//    void sendBulkEmailsByDateTime_ShouldHandleEmptyList() {
//        emailService.sendBulkEmailsByDateTime(Collections.emptyList(), "Subj", "Text", LocalDateTime.now());
//        verify(taskScheduler, never()).schedule(any(Runnable.class), any(Date.class));
//    }
//
//    @Test
//    void sendSimpleEmailSuccess() throws InterruptedException {
//        emailService.sendSimpleEmail(testToEmail, subject, text);
//        Thread.sleep(1000); // Или используйте Awaitility для более надёжного ожидания
//        verify(mailSender, times(1)).send(any(SimpleMailMessage.class));
//
//    }
//
//    @Test
//    void sendHtmlEmailSuccess() throws Exception {
//        ReflectionTestUtils.setField(emailService, "email", testFromEmail);
//        String subject = "HTML письмо";
//        String templateName = "test-template";
//        Map<String, Object> variables = Map.of("name", "Иван");
//        String expectedHtml = "<html>Привет, Иван!</html>";
//        MimeMessage mimeMessage = mock(MimeMessage.class);
//        when(mailSender.createMimeMessage()).thenReturn(mimeMessage);
//        when(templateEngine.process(eq(templateName), any(Context.class)))
//                .thenReturn(expectedHtml);
//        emailService.sendHtmlEmail(testToEmail, subject, templateName, variables);
//        ArgumentCaptor<Context> contextCaptor = ArgumentCaptor.forClass(Context.class);
//        verify(templateEngine).process(eq(templateName), contextCaptor.capture());
//        Context usedContext = contextCaptor.getValue();
//        assertEquals("Иван", usedContext.getVariable("name"));
//        verify(mailSender).send(mimeMessage);
//    }
//
////    @Test
////    void sendHtmlEmailToProcessException() {
////        // Имитируем ошибку при создании письма
////        when(mailSender.createMimeMessage()).thenThrow(new RuntimeException("Ошибка сервера"));
////
////        // Проверяем что метод не бросает исключение
////        assertDoesNotThrow(() ->
////                emailService.sendHtmlEmail(
////                        testToEmail,
////                        "Тема",
////                        "шаблон",
////                        Map.of()
////                )
////        );
////    }
//}


import com.sam.yoga.service.EmailService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.thymeleaf.TemplateEngine;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @Mock
    private TemplateEngine templateEngine;

    @Mock
    private ThreadPoolTaskScheduler taskScheduler;

    @InjectMocks
    private EmailService emailService;

    private final String testFromEmail = "test@example.com";
    private final String testToEmail = "recipient@example.com";
    private final String subject = "Test Subject";
    private final String text = "Test Message";
    private final List<String> emails = List.of("one@test.com", "two@test.com");
    private final LocalDateTime date = LocalDateTime.now().plusSeconds(2);


//TODO 2 methods


//    @Test
//    void sendSimpleEmails_ShouldSendAEmail() {
//        try {
//            SimpleMailMessage message = new SimpleMailMessage();
//            message.setFrom(testToEmail);
//            message.setTo(testToEmail);
//            message.setSubject(subject);
//            message.setText(text);
//            mailSender.send(message);
//        } catch (Exception e) {
//            log.error("Ошибка при отправке письма на почту {}. Ошибка: {} ", to, e.getMessage());
//        }
//        // Act
//        emailService.sendSimpleEmails(testToEmail, subject, text);
//
//        // Assert
//        verify(mailSender, timeout(1000)).send(any(SimpleMailMessage.class));
//    }
//
//    @Test
//    void sendEmails_ShouldSendToAllRecipients() {
//        // Act
//        emailService.sendEmails(emails, subject, text);
//
//        // Assert
//        verify(mailSender, timeout(2000).times(2)).send(any(SimpleMailMessage.class));
//    }

    @Test
    void sendASimpleEmailByDataTime_ShouldScheduleTask() {
        // Act
        emailService.sendSimpleEmailByDataTime(testToEmail, subject, text, date);

        // Assert
        var taskCaptor = ArgumentCaptor.forClass(Runnable.class);
        ArgumentCaptor<Date> dateCaptor = ArgumentCaptor.forClass(Date.class);

        verify(taskScheduler).schedule(taskCaptor.capture(), dateCaptor.capture());

        // Execute task manually
        taskCaptor.getValue().run();
        verify(mailSender).send(any(SimpleMailMessage.class));
    }

    @Test
    void sendBulkEmailsByDateTime_ShouldScheduleAllEmails() {
        // Act
        emailService.sendBulkEmailsByDateTime(emails, subject, text, date);

        // Assert
        verify(taskScheduler, times(2)).schedule(any(Runnable.class), any(Date.class));
    }

    @Test
    void sendBulkEmailsByDateTime_ShouldHandleEmptyList() {
        // Act
        emailService.sendBulkEmailsByDateTime(Collections.emptyList(), subject, text, date);

        // Assert
        verify(taskScheduler, never()).schedule(any(Runnable.class), any(Date.class));
    }

//    @Test
//    void sendHtmlEmail_ShouldProcessTemplateAndSend() throws Exception {
//        // Arrange
//        String templateName = "test-template";
//        Map<String, Object> variables = Map.of("name", "Иван");
//        String expectedHtml = "<html>Привет, Иван!</html>";
//
//        when(templateEngine.process(any(templateName), any(Context.class)))
//                .thenReturn(expectedHtml);
//
//        // Act
//        emailService.sendHtmlEmail(testToEmail, subject, templateName, variables);
//
//        // Assert
//        verify(templateEngine).process(eq(templateName), any(Context.class));
//        verify(mailSender).send(any(MimeMessage.class));
//    }
}