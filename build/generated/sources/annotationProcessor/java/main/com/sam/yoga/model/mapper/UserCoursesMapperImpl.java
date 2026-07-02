package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor"
)
@Component
public class UserCoursesMapperImpl implements UserCoursesMapper {

    @Override
    public User userCoursesDtoToUser(UserCoursesDto userCoursesDto) {
        if ( userCoursesDto == null ) {
            return null;
        }

        User user = new User();

        user.setName( userCoursesDto.getName() );
        user.setEmail( userCoursesDto.getEmail() );

        return user;
    }

    @Override
    public UserCoursesDto userToUserCoursesDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserCoursesDto userCoursesDto = new UserCoursesDto();

        userCoursesDto.setName( user.getName() );
        userCoursesDto.setEmail( user.getEmail() );

        return userCoursesDto;
    }

    @Override
    public Activity userCoursesDtoToActivity(UserCoursesDto userCoursesDto) {
        if ( userCoursesDto == null ) {
            return null;
        }

        Activity activity = new Activity();

        activity.setCourse( userCoursesDto.getCourse() );

        return activity;
    }
}
