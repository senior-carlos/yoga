package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserCoursesMapper {

    User userCoursesDtoToUser(UserCoursesDto userCoursesDto);

    UserCoursesDto userToUserCoursesDto(User user);

    Activity userCoursesDtoToActivity(UserCoursesDto userCoursesDto);
//TODO set jsonignore to courseDescription

//    private String course(String course) {
//        return Arrays.stream(Courses.values())
//                .map(x -> x.valueOf(course))
//                .findFirst()
//                .map(x -> x.getParameter())
//                .get();
//    }

}
