package com.codewithsudha.blog.controllers;


import com.codewithsudha.blog.payloads.ApiResponse;
import com.codewithsudha.blog.payloads.UserDto;
import com.codewithsudha.blog.services.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Users", description = "Manage user accounts")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

   //POST - create user
//    @PostMapping("/")
//    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto){
//
//        UserDto createUserDto = this.userService.createUser(userDto);
//        return new ResponseEntity<>(createUserDto, HttpStatus.CREATED);
//    }

    //PUT - update user
    @Operation(summary = "Update user by ID")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/{userId}")
     public ResponseEntity<UserDto> updateUser(@Valid @RequestBody UserDto userDto,@PathVariable("userId") Integer uid){
        UserDto updatedUser = this.userService.updateUser(userDto,uid);
        return  ResponseEntity.ok(updatedUser);
    }

    //DELETE - delete user
    @Operation(summary = "Delete user by ID")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
     @DeleteMapping("/{userId}")
     public ResponseEntity<ApiResponse> deleteUser(@PathVariable("userId") Integer uid){
        this.userService.deleteUser(uid);
        return new ResponseEntity<ApiResponse>(new ApiResponse("User deleted successfully",true),HttpStatus.OK);
     }


   //GET - get all users
   @Operation(summary = "Get all users")
    @GetMapping("/")
    public ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.ok(this.userService.getAllUsers());
  }

  //GET - get single user
    @Operation(summary = "Get single user by ID")
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getSingleUser(@PathVariable Integer userId){
        return ResponseEntity.ok(this.userService.getUserById(userId));
    }


}
