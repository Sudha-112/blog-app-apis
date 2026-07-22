package com.codewithsudha.blog.services;

import com.codewithsudha.blog.entities.User;
import com.codewithsudha.blog.payloads.UserDto;

import java.util.List;

public interface UserService {

   UserDto createUser(UserDto userDto);

   UserDto updateUser(UserDto user, Integer userId);

   UserDto getUserById(Integer userId);

   List<UserDto> getAllUsers();

   void deleteUser(Integer userId);

}
