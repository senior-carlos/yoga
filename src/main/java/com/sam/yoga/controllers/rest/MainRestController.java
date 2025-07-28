package com.sam.yoga.controllers.rest;

import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.service.YogaUsersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

import static com.sam.yoga.constants.Consts.*;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = MainRestController.REST_URL, produces = MediaType.APPLICATION_JSON_VALUE)
public class MainRestController {
    static final String REST_URL = "/rest";
    //TODO swagger

    private final YogaUsersService yogaUsersService;

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createWithLocation(@RequestBody UserCoursesDto userCoursesDto) {
        if (yogaUsersService.isUserInDB(userCoursesDto)) {
            return ResponseEntity.ok(yogaUsersService.saveUser(userCoursesDto));

        } else {
            return ResponseEntity.ofNullable(USER_WAS_CREATED);
        }
    }
    //TODO check update with mail
    @PutMapping(value = "/put", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> updateUser(@RequestBody UserCoursesDto userCoursesDto) {
        Optional<User> optionalUser = yogaUsersService.findUserByEmail(userCoursesDto.getEmail());
        if (optionalUser.isPresent()) {
            yogaUsersService.updateUser(userCoursesDto);
            if (yogaUsersService.isCourseWasInUser()){
                log.info("Пользователь с почтой {} выбрал тот же курс",userCoursesDto.getEmail());
                return ResponseEntity.ofNullable("Данный курс Вы уже приобрели");
            }
            else{
                log.info("Пользователь с почтой {} приобрел новый курс {}",userCoursesDto.getEmail(),userCoursesDto.getCourse());
                return ResponseEntity.ok(optionalUser.get());
            }
        } else {
            return ResponseEntity.notFound().build();
        }
    }



    @GetMapping(value = "/users",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<User>> getAllUsers() {
        var users = yogaUsersService.getAllUsers();
        log.info("Users fetched: " + users.size()); // Log the size
        return ResponseEntity.ok(yogaUsersService.getAllUsers());
    }

    @GetMapping(value = "/user/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUserById(@PathVariable Long id) {
        var user=yogaUsersService.getUserById(id);
        if(user.isPresent()){
            return ResponseEntity.ok(user.get());
        }
        else{
            return ResponseEntity.ofNullable(THE_USER_DIDN_T_FIND);
        }
    }

    @GetMapping(value = "/user/mail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<User> getUserByEmail(@PathVariable String email) {
        var user = yogaUsersService.findUserByEmail(email);
        return user != null ? ResponseEntity.ok(user.get()) : ResponseEntity.notFound().build();
    }



    @DeleteMapping(value = "/user_delete_id/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteUserById(@PathVariable Long id) {
        var user = yogaUsersService.findUserById(id);
        if (user.isPresent()) {
            yogaUsersService.deleteUserById(id);
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.ofNullable(THE_USER_DIDN_T_FIND);
        }
    }

    @DeleteMapping(value = "/user_delete_by_mail/{email}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> deleteUserByEmail(@PathVariable String email) {
        var userf=yogaUsersService.findUserByEmail(email);
        var user = yogaUsersService.deleteUserByEmail(email);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());
        } else {
            return ResponseEntity.ofNullable(THE_USER_DIDN_T_FIND);
        }
    }

    @DeleteMapping(value = "/delete/users", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Long>> deleteUsersById(@RequestParam("ids") List<Long> ids) {
       return ResponseEntity.ok(yogaUsersService.deleteUsersById(ids));
    }

}
