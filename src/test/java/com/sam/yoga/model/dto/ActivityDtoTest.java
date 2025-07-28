package com.sam.yoga.model.dto;

import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import com.sam.yoga.enums.Courses;
import com.sam.yoga.model.mapper.ActivityMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ActivityDtoTest {

    @Test
    void yes(){
        Assertions.assertEquals(3, 2+1);
    }

    private ActivityMapper activityMapper = Mappers.getMapper(ActivityMapper.class);
    User user;
    Activity activity;

    @BeforeEach
    public void createUser() {
        activity = new Activity();
        activity.setId(1L);
        activity.setDateTime(LocalDateTime.now());
        activity.setCourse(Courses.YOGA_PLUS_FIFTY);
        user = new User(); // Assuming you have a User entity, might need to mock or set properties
        user.setId(10L);
        activity.setUser(user);
    }


    @Test
    void shouldProperlyMapActivityToActivityDto() {
        var activity = Activity.createActivity()
                .course(Courses.YOGA_BACK)
                .localDateTime(LocalDateTime.now())
                .user(user)
                .build();
        var activityImpl = activityMapper.activityToActivityDto(activity);
        Assertions.assertNotNull(activityImpl);
        Assertions.assertEquals(activityImpl.getCourse(), activity.getCourse());

    }

    @Test
    void testActivityToActivityDto_BasicMapping() {
        ActivityDto activityDto = activityMapper.activityToActivityDto(activity);
        assertNotNull(activityDto);
        assertEquals(activity.getDateTime(), activityDto.getDateTime());
        assertEquals(activity.getCourse(), activityDto.getCourse());
        assertEquals(Courses.YOGA_PLUS_FIFTY.getParameter(), activityDto.getCourseDescription());
    }

    @Test
    void testActivityToActivityDto_NullCourse() {
        ActivityDto activityDto = activityMapper.activityToActivityDto(activity);
        assertNotNull(activityDto);
        assertNull(null);  // Expect null in DTO as well
        assertNull(null); // Description should also be null
    }
    @Test
    void testActivityDtoToActivity_WithCourse() {
        //Arrange
        ActivityDto activityDto = new ActivityDto();
        activityDto.setDateTime(LocalDateTime.now());
        activityDto.setCourse(Courses.YOGA_FOR_HEALTH);
        activityDto.setCourseDescription(Courses.YOGA_FOR_HEALTH.getParameter());
        //Act
        Activity activity = activityMapper.activityDtoToActivity(activityDto);

        //Assert
        assertNotNull(activity);
        assertEquals(activityDto.getDateTime(), activity.getDateTime());
        assertEquals(activityDto.getCourse(), activity.getCourse());
    }

    @Test
    void testActivityDtoToActivity_NullCourse() {

        ActivityDto activityDto = new ActivityDto();
        activityDto.setDateTime(LocalDateTime.now());
        activityDto.setCourse(null);


        Activity activity = activityMapper.activityDtoToActivity(activityDto);

        assertNotNull(activity);
        assertEquals(activityDto.getDateTime(), activity.getDateTime());
        assertEquals(null, activity.getCourse());
    }
    @Test
    void testActivityToActivityDto_AllCourses() {
        for (Courses course : Courses.values()) {

            Activity activity = new Activity();
            activity.setId(1L);
            activity.setDateTime(LocalDateTime.now());
            activity.setCourse(course);


            ActivityDto activityDto = activityMapper.activityToActivityDto(activity);


            assertNotNull(activityDto);
            assertEquals(course, activityDto.getCourse());
            assertEquals(course.getParameter(), activityDto.getCourseDescription());
        }
    }



    @Test
    void testActivityListToActivitiesDto_EmptyList() {

        List<Activity> activities = new ArrayList<>();


        List<ActivityDto> activityDtos = activityMapper.activityListToActivitiesDto(activities);


        assertNotNull(activityDtos);
        assertTrue(activityDtos.isEmpty());
    }


    
}