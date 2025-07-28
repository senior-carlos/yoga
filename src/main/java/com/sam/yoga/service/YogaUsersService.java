package com.sam.yoga.service;

import com.sam.yoga.config.security.EncryptorConvertor;
import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.model.mapper.ActivityMapper;
import com.sam.yoga.model.mapper.UserCoursesMapper;
import com.sam.yoga.repository.ActivityRepository;
import com.sam.yoga.repository.YogaUsersRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
@Slf4j
public class YogaUsersService {

    private final YogaUsersRepository yogaUsersRepository;
    private final ActivityRepository activityRepository;
    private final UserCoursesMapper userCoursesMapper;
    private final ActivityMapper activityMapper;
    private final CryptoService cryptoService;

    @Getter
    private boolean isCourseWasInUser = true;

    public boolean isUserInDB(UserCoursesDto userCoursesDto) {
        User userGet = userCoursesMapper.userCoursesDtoToUser(userCoursesDto);
        var t = yogaUsersRepository.findAll();
        var is = false;
        for (int i = 0; i < t.size(); i++) {
            is = userCoursesDto.getEmail().equals(t.get(i).getEmail());
            if (is) {
                break;
            }
        }

        return is;
    }

    @Transactional
    public User saveUser(UserCoursesDto userCoursesDto) {
        userCoursesDto.setEmail(toStandartRFC5321(userCoursesDto.getEmail()));
        User userGet = userCoursesMapper.userCoursesDtoToUser(userCoursesDto);
        Activity activity = activityMapper.userCoursesDtoToActivity(userCoursesDto);
        setTimeToActivity(activity);
//        String encryptedEmail = cryptoService.encrypt(userGet.getEmail());

        Optional<User> userOptional = findUserByEmail(userCoursesDto.getEmail());
        return userOptional.orElseGet(() -> saveUserToDB(userGet, activity));
    }

    @Transactional(timeout = 5)
    public void updateUser(UserCoursesDto userCoursesDto) {
        userCoursesDto.setEmail(toStandartRFC5321(userCoursesDto.getEmail()));
        User userGet = userCoursesMapper.userCoursesDtoToUser(userCoursesDto);
        Activity activity = activityMapper.userCoursesDtoToActivity(userCoursesDto);
        setTimeToActivity(activity);
        Optional<User> userOptional = findUserByEmail(userGet.getEmail());
        isCourseWasInUser = userOptional.get().getActivities().stream()
                .anyMatch(x -> x.getCourse().equals(userCoursesDto.getCourse()));
        User user = isCourseWasInUser
                ? userOptional.get() : updateUserInDB(userOptional, activity);
    }

    public List<User> getAllUsers() {
        return yogaUsersRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return yogaUsersRepository.findById(id);
    }

    @Transactional
    public void deleteUserById(Long id) {
        yogaUsersRepository.deleteById(id);
    }

    @Transactional
    public List<Long> deleteUsersById(List<Long> ids) {
        Set<Long> idSet = new HashSet<>(ids);
        List<Long> idList = yogaUsersRepository.findAll()
                .stream()
                .map(User::getId) // Assuming YogaUser has a method getId()
                .filter(idSet::contains)
                .toList();
        for (Long id : idList) {
            yogaUsersRepository.deleteById(id);
        }
        return idList;
    }

    @Transactional(readOnly = true)
    public Optional<User> findUserById(long id) {
        return yogaUsersRepository.findById(id);
    }

    @Transactional
    public Optional<User> deleteUserByEmail(String email) {
        Optional<User> user = findUserByEmail(email);
        if (user.isPresent()) {
            yogaUsersRepository.deleteById(user.get().getId());
        }
        return user;
    }

    //TODO do local date, compare time with you service
    private LocalDateTime localDateTimeNow() {
        return LocalDateTime.now();
    }

    private void setTimeToActivity(Activity activity) {
        activity.setDateTime(localDateTimeNow());
    }

    //TODO
    public Optional<User> findUserByEmail(String email) {
        String normalizedEmail = toStandartRFC5321(email);
        return yogaUsersRepository.findAll().stream()
                .filter(x ->
                        (x.getEmail()).equals(normalizedEmail))
                .findFirst();
    }

    private User updateUserInDB(Optional<User> userOptional, Activity activity) {

        User updateUser = yogaUsersRepository.findById(userOptional.get().getId()).orElseThrow();
        updateUser.getActivities().add(activity);
        activity.setUser(updateUser);
        yogaUsersRepository.save(updateUser);
        log.info("Пользователь добавил курс");
        return updateUser;
    }

    private User saveUserToDB(User userGet, Activity activity) {
        userGet.setActivities(new ArrayList<>());
        activity.setUser(userGet);
        userGet.getActivities().add(activity);
        var user = yogaUsersRepository.save(userGet);
        log.info("Новый пользователь создан");
        return user;
    }

    private String toStandartRFC5321(String email) {
        String[] parts = email.split("@");
        String localPart = parts[0];
        String domainPart = parts[1].toLowerCase();
        return localPart + "@" + domainPart;
    }

}
