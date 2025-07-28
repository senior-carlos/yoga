package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.ActivityDto;
import com.sam.yoga.model.dto.ToAdminDto;
import com.sam.yoga.model.dto.UserDto;
import com.sam.yoga.model.entity.Activity;
import com.sam.yoga.model.entity.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ToAdminMapper {
    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "email", source = "user.email")
    @Mapping(target = "comment", source = "user.comment")
    @Mapping(target = "activities", source = "activity")
    ToAdminDto userToAdminDto(User user, List<Activity> activity);
}
