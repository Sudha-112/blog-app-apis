package com.codewithsudha.blog.repositories;

import com.codewithsudha.blog.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role, Integer> {
}
