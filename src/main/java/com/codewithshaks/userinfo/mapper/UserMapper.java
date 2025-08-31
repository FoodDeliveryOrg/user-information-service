package com.codewithshaks.userinfo.mapper;

import com.codewithshaks.userinfo.dto.UserDTO;
import com.codewithshaks.userinfo.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserMapper {

    UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);
    User mapUserDTOtoUser(UserDTO userDTO);
    UserDTO mapUserToUserDTO(User user);
}
