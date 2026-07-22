package com.codewithsudha.blog.services.Impl;

import java.util.*;
import java.util.stream.Collectors;

import com.codewithsudha.blog.config.AppConstants;
import com.codewithsudha.blog.exceptions.*;
import com.codewithsudha.blog.payloads.UserDto;
import com.codewithsudha.blog.repositories.UserRepo;
import com.codewithsudha.blog.services.UserService;
import com.codewithsudha.blog.repositories.*;
import com.codewithsudha.blog.entities.*;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.codewithsudha.blog.repositories.RoleRepo;

@Service
public class UserServiceImpl implements UserService {   //This class is the implementation of the interface

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = this.dtoToUser(userDto);
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        // Default ROLE_USER assign karo har naye user ko

        Role role = this.roleRepo.findById(AppConstants.ROLE_USER)
                .orElseThrow(() -> new RuntimeException("Role not found"));
        user.getRoles().add(role);

        User savedUser = this.userRepo.save(user);
        return this.userToDto(savedUser);
    }

    @Override
    public UserDto updateUser(UserDto userDto, Integer userId){

        User user = this.userRepo.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User"," Id ", userId));

        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setAbout(userDto.getAbout());

       User updatedUser =  this.userRepo.save(user);
       UserDto userDto1 =  this.userToDto(updatedUser);
       return userDto1;

    }

    @Override
    public UserDto getUserById(Integer userId){

        User user = this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "Id", userId));
        return this.userToDto(user);

    }

    @Override
    public List<UserDto> getAllUsers(){

        List<User> users = this.userRepo.findAll();
        List<UserDto> userDtos =  users.stream().map(user->this.userToDto(user)).collect(Collectors.toList());  // lambda expression

        return userDtos;
    }

    @Override
    public void deleteUser(Integer userId){

       User user =  this.userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", " Id ", userId));

       user.getRoles().clear();  // first delete entries in roles
       this.userRepo.save(user);  // then delete in users table
       this.userRepo.delete(user);
    }

    public User dtoToUser(UserDto userDto){  // converting UserDto into User entity
          User user  = this.modelMapper.map(userDto,User.class);

        return user;

    }

    public UserDto userToDto(User user){  // converting User entity into UserDto

        UserDto userDto = this.modelMapper.map(user,UserDto.class);

        return userDto;

    }

}
