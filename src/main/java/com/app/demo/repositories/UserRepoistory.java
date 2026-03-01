package com.app.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.demo.models.User;

public interface UserRepoistory extends JpaRepository<User, Long>  {
    Optional<User> findUserByEmail(String email);
}
