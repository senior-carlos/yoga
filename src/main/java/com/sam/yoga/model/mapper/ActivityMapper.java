package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.ActivityDto;
import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.Activity;
import org.mapstruct.*;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_DEFAULT)
public interface ActivityMapper {

    @Mapping(target = "courseDescription", expression = "java(activity.getCourse().getParameter())")
    @Mapping(target = "course", source = "course")
    ActivityDto activityToActivityDto(Activity activity);
    @Mapping(target = "course", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_DEFAULT)
    Activity activityDtoToActivity(ActivityDto activity);

    @Mapping(target = "courseDescription", expression = "java(activity.getCourse().getParameter())")
    @Mapping(target = "course", source = "course")
    UserCoursesDto activityToUserCoursesDto(Activity activity);

    @Mapping(target = "course", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.SET_TO_DEFAULT)
    Activity userCoursesDtoToActivity(UserCoursesDto userCoursesDto);





    List<ActivityDto> activityListToActivitiesDto(List<Activity> activityList);
}
