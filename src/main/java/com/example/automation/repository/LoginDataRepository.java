package com.example.automation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.automation.entity.LoginData;

public interface LoginDataRepository extends JpaRepository<LoginData, Integer> {
}
