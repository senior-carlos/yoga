package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.ActivityDto;
import com.sam.yoga.model.dto.UserCoursesDto;
import com.sam.yoga.model.entity.Activity;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor"
)
@Component
public class ActivityMapperImpl implements ActivityMapper {

    @Override
    public ActivityDto activityToActivityDto(Activity activity) {

        ActivityDto activityDto = new ActivityDto();

        if ( activity != null ) {
            activityDto.setCourse( activity.getCourse() );
            activityDto.setDateTime( activity.getDateTime() );
        }
        activityDto.setCourseDescription( activity.getCourse().getParameter() );

        return activityDto;
    }

    @Override
    public Activity activityDtoToActivity(ActivityDto activity) {

        Activity activity1 = new Activity();

        if ( activity != null ) {
            activity1.setCourse( activity.getCourse() );
            activity1.setDateTime( activity.getDateTime() );
        }

        return activity1;
    }

    @Override
    public UserCoursesDto activityToUserCoursesDto(Activity activity) {

        UserCoursesDto userCoursesDto = new UserCoursesDto();

        if ( activity != null ) {
            userCoursesDto.setCourse( activity.getCourse() );
        }
        userCoursesDto.setCourseDescription( activity.getCourse().getParameter() );

        return userCoursesDto;
    }

    @Override
    public Activity userCoursesDtoToActivity(UserCoursesDto userCoursesDto) {

        Activity activity = new Activity();

        if ( userCoursesDto != null ) {
            activity.setCourse( userCoursesDto.getCourse() );
        }

        return activity;
    }

    @Override
    public List<ActivityDto> activityListToActivitiesDto(List<Activity> activityList) {
        if ( activityList == null ) {
            return new ArrayList<ActivityDto>();
        }

        List<ActivityDto> list = new ArrayList<ActivityDto>( activityList.size() );
        for ( Activity activity : activityList ) {
            list.add( activityToActivityDto( activity ) );
        }

        return list;
    }
}
