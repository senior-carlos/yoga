package com.sam.yoga.controllers.ui;

import com.sam.yoga.model.entity.User;
import com.sam.yoga.service.EmailService;
import com.sam.yoga.service.YogaUsersService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final EmailService emailService;
    private final YogaUsersService usersService;

    @GetMapping("/cabinet")
    public String getCabinetPage(Model model) {
        loadUsersToModel(model);
        return "admin/th_index";
    }

    @GetMapping("/mail")
    public String getMailPage(Model model) {
        loadUsersToModel(model);
        return "admin/th_mail";
    }

    @GetMapping("/clients")
    public String workWithDBClients(Model model) {
        loadUsersToModel(model);
        return "admin/th_db_clients";
    }


    //TODO
    @PostMapping("/mail/send")
    public void sendLettersRightNow(@Valid @RequestBody Set<String> recipients
            , @RequestBody String subject
            , @RequestBody String text) {
        emailService.sendEmailsWithResults(recipients, subject, text);
    }

//    @PostMapping("/mail/send-by-scheduler")
//    public void sendLettersByScheduler(@Valid @RequestBody List<String> recipients
//            , @RequestBody String subject
//            , @RequestBody String text
//            , LocalDateTime sentTimeToSendMessage) {
//        emailService.sendBulkEmailsByDateTime(recipients, subject, text, sentTimeToSendMessage);
//    }

    private void loadUsersToModel(Model model) {
        List<User> users = usersService.getAllUsers();
        model.addAttribute("users", users);
    }

}
