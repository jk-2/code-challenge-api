package com.workflex.codechallenge.repositories;

import com.workflex.codechallenge.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> { }