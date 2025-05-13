package com.fatma.Formations2.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.fatma.Formations2.entities.User;


public interface UserRepository extends JpaRepository<User, Long> {
User findByUsername (String username);
}
