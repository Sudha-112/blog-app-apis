package com.codewithsudha.blog.security;

import com.codewithsudha.blog.entities.User;
import com.codewithsudha.blog.exceptions.ResourceNotFoundException;
import com.codewithsudha.blog.repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailService implements UserDetailsService {


    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        //loading user from databases by (username = email)

        User user = this.userRepo.findByEmail(username).orElseThrow(()-> new ResourceNotFoundException("User","Email : " + username,0));

       return user;
    }
}
