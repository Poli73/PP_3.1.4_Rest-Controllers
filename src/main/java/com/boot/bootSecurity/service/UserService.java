package com.boot.bootSecurity.service;

import com.boot.bootSecurity.dto.UserDto;
import com.boot.bootSecurity.dto.UserResponseDto;

import java.util.List;

public interface UserService {
    List<UserResponseDto> getAllUsersDto();

    UserResponseDto getUserDtoById(Long id);

    UserResponseDto createUser(UserDto userDto);

    UserResponseDto updateUser(Long id, UserDto userDto);

    void deleteUser(Long id);
}
