package com.example.automation.service;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.springframework.stereotype.Service;

import com.example.automation.entity.LoginData;
import com.example.automation.repository.LoginDataRepository;

import jakarta.annotation.PostConstruct;

@Service
public class AutomationService {

    private final WebDriver driver;
    private final LoginDataRepository repository;

    public AutomationService(WebDriver driver, LoginDataRepository repository) {
        this.driver = driver;
        this.repository = repository;
    }

    @PostConstruct
    public void runAutomation() {

        List<LoginData> users = repository.findAll();

        driver.get("https://example.com/login");

        for (LoginData user : users) {

            driver.findElement(By.id("username"))
                    .sendKeys(user.getUsername());

            driver.findElement(By.id("password"))
                    .sendKeys(user.getPassword());

            driver.findElement(By.id("loginBtn")).click();
        }
    }
}
