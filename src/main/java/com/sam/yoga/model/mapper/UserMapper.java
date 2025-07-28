package com.sam.yoga.model.mapper;

import com.sam.yoga.model.dto.UserDto;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.factory.Mappers;
import com.sam.yoga.model.entity.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
//    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", ignore = true)
    UserDto userToUserDto (User user);//map User to UserDto
    List<UserDto> usersToUsersDto(List<User> userList);
}
