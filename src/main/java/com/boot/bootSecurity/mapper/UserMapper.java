package com.boot.bootSecurity.mapper;

import com.boot.bootSecurity.dto.UserDto;
import com.boot.bootSecurity.dto.UserResponseDto;
import com.boot.bootSecurity.model.Role;
import com.boot.bootSecurity.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    User toEntity(UserDto userDto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "roles", ignore = true)
    void updateUserFromDto(UserDto userDto, @MappingTarget User user);

    @Mapping(target = "roles", expression = "java(mapRoles(user))")
    UserResponseDto toResponseDto(User user);

    default List<String> mapRoles(User user) {
        return user.getRoles().stream()
                .map(Role::getName)
                .toList();
    }
}

