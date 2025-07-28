package com.sam.yoga.controllers.ui;

import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.enums.Courses;
import com.sam.yoga.service.YogaUsersService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;

import java.util.Optional;

@RequiredArgsConstructor
@Controller
@RequestMapping("/")
@Slf4j

public class MainController {
    private final YogaUsersService userService;

    @GetMapping()
    public String showUserForm1(Model model) {
        model.addAttribute("userCoursesDto", new UserCoursesDto());
        model.addAttribute("courses", Courses.values());
        return "public/th_main";
    }

    @PostMapping("/buy-course")
    public String saveUser(@Valid @ModelAttribute("userCoursesDto") UserCoursesDto userCoursesDto, BindingResult result, Model model,
                           @Valid @ModelAttribute("course") Courses course, HttpServletRequest request, HttpServletResponse response) {

        CsrfToken csrfToken = (CsrfToken) request.getAttribute("_csrf");
        if (csrfToken == null || !csrfToken.getToken().equals(request.getParameter(csrfToken.getParameterName()))) {
            log.error("CSRF token validation failed");
            log.info("csrf= "+request.getParameter(csrfToken.getParameterName()));
            response.setStatus(HttpStatus.FORBIDDEN.value());
            return "/public/th_error"; // Страница ошибки CSRF
        }
        if (result.hasErrors()) {
            model.addAttribute("courses", Courses.values());
            findError(userCoursesDto, result);
            return "/public/th_main";
        }
        Optional<User> optionalUser=Optional.empty() ;
        boolean isUser=userService.isUserInDB(userCoursesDto);
        if (isUser){
            optionalUser = userService.findUserByEmail(userCoursesDto.getEmail());
        }
        userCoursesDto.setCourse(course);
        if (optionalUser.isPresent()) {
            var courseIsUser = optionalUser.get()
                    .getActivities()
                    .stream()
                    .anyMatch(x -> x.getCourse().equals(userCoursesDto.getCourse()));
            if (courseIsUser) {
                //TODO set cheking in front
                model.addAttribute("userCoursesDto", userCoursesDto);
                model.addAttribute("courses", Courses.values());
                result.rejectValue("course", "error.userCoursesDto", "Пользователь с почтой: " + userCoursesDto.getEmail() + " уже использует данный курс");
                model.addAttribute("errorAnchor", "register"); // Добавляем якорь
                return "/public/th_main";
            }
            userService.updateUser(userCoursesDto);
            return "redirect:/success_pay";
        } else {
            userService.saveUser(userCoursesDto);
            return "redirect:/success_pay";
        }

    }

    @GetMapping("/success_pay")
    public String showSuccessPage(HttpServletResponse response) {
        response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setHeader("Expires", "0");
        return "/public/th_success_pay";
    }

    private static void findError(UserCoursesDto userCoursesDto, BindingResult result) {
        if (result.getFieldError().getField().equals("name")) {
            if ((userCoursesDto.getName() == null) || (userCoursesDto.getName().isEmpty())) {
                result.rejectValue("name", "nameError", "Введите имя");
            } else {
                result.rejectValue("name", "nameError", "Имя должно содержать буквы латиницы или кириллицы");
            }

        } else if (result.getFieldError().getField().equals("email")) {
            result.rejectValue("email", "emailError", "Некорректно введена почта");
        } else if (result.getFieldError().getField().equals("course") || result.getFieldError().getField().equals("courseYoga")) {
            result.rejectValue("course", "error.userCoursesDto", "Выберите курс");
        }
    }
}
