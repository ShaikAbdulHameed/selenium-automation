package com.example.automation;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.automation.service.AutomationService;

@RestController
@RequestMapping("/automation")
public class AutomationController {

    private final AutomationService service;

    public AutomationController(AutomationService service) {
        this.service = service;
    }

    @GetMapping("/run")
    public String runAutomation() {
        service.runAutomation();
        return "Automation started";
    }
}
