package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.ActivityDto;
import com.sam.yoga.model.dto.ToAdminDto;
import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor"
)
@Component
public class ToAdminMapperImpl implements ToAdminMapper {

    @Override
    public ToAdminDto userToAdminDto(User user, List<Activity> activity) {
        if ( user == null && activity == null ) {
            return null;
        }

        ToAdminDto toAdminDto = new ToAdminDto();

        if ( user != null ) {
            toAdminDto.setId( user.getId() );
            toAdminDto.setName( user.getName() );
            toAdminDto.setEmail( user.getEmail() );
            toAdminDto.setComment( user.getComment() );
        }
        toAdminDto.setActivities( activityListToActivityDtoList( activity ) );

        return toAdminDto;
    }

    protected ActivityDto activityToActivityDto(Activity activity) {
        if ( activity == null ) {
            return null;
        }

        ActivityDto activityDto = new ActivityDto();

        activityDto.setDateTime( activity.getDateTime() );
        activityDto.setCourse( activity.getCourse() );

        return activityDto;
    }

    protected List<ActivityDto> activityListToActivityDtoList(List<Activity> list) {
        if ( list == null ) {
            return null;
        }

        List<ActivityDto> list1 = new ArrayList<ActivityDto>( list.size() );
        for ( Activity activity : list ) {
            list1.add( activityToActivityDto( activity ) );
        }

        return list1;
    }
}
