package com.tka.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tka.entity.User;

public interface UserRepository extends JpaRepository<User, String> {
    User findByUsername(String username); // assuming 'username' is the primary key
}
