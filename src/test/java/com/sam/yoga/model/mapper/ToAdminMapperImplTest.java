package com.sam.yoga.model.mapper;

import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.enums.Courses;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

class ToAdminMapperImplTest {

    private final ToAdminMapper toAdminMapper = Mappers.getMapper(ToAdminMapper.class);
    private final ActivityMapper activityMapper=Mappers.getMapper(ActivityMapper.class);
    User user;
    Activity activity;
    Activity activity2;

    @BeforeEach
    public void createEntities() {
        activity = new Activity();
        activity.setId(1L);
        activity.setCourse(Courses.YOGA_FOR_HEALTH);
        activity.setDateTime(LocalDateTime.now());
        activity2 = new Activity();
        activity2.setId(2L);
        activity2.setCourse(Courses.YOGA_PLUS_FIFTY);
        activity2.setDateTime(LocalDateTime.now());
        user = new User();
        user.setId(1L);
        user.setEmail("test@mail.ru");
        user.setName("Sameer");
        user.setActivities(List.of(activity,activity2));
        activity.setUser(user);
        activity2.setUser(user);
    }

    @Test
    void shouldProperlyMapUserAndActivityToAdminMapper() {
        var list=new ArrayList<Activity>();
        var activityDto=activityMapper.activityToActivityDto(activity);
        list.add(activity);
        list.add(activity2);
        var toAdminDto=toAdminMapper.userToAdminDto(user,list);
        Assertions.assertNotNull(toAdminDto);
        Assertions.assertEquals(activityDto.getDateTime(), toAdminDto.getActivities().get(0).getDateTime());
        Assertions.assertEquals(activityDto.getCourse(), toAdminDto.getActivities().get(0).getCourse());
    }
}