package com.Ex4.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ex4.Entity.User;

public interface UserRepository extends JpaRepository<User,Long> {
Optional<User> findByUsername(String userName) ;
}
