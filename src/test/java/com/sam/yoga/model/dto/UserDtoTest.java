package com.sam.yoga.model.dto;

import com.sam.yoga.model.entity.User;
import com.sam.yoga.model.mapper.UserMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import static org.junit.jupiter.api.Assertions.*;

class UserDtoTest {
    private UserMapper userMapper= Mappers.getMapper(UserMapper.class);

//
//    @Test
//    void shouldProperlyMapUserToDto() {
//        var user = new User();
//        user.setEmail("test@mail.ru");
//        UserDto userDto = userMapper.userToUserDto(user);
//        Assertions.assertNotNull(userDto);
//        Assertions.assertEquals("112345678901", userDto.getPhoneNumber());
//    }

}