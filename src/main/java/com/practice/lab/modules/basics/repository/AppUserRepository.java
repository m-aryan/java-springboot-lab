package com.practice.lab.modules.basics.repository;

import com.practice.lab.modules.basics.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    boolean existsByEmail(String email);
}
