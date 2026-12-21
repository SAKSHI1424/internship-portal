package com.innovatehive.portal.controller;

import com.innovatehive.portal.dto.ApplicationResponse;
import com.innovatehive.portal.service.ApplicationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final ApplicationService applicationService;

    public AdminController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/applications")
    public List<ApplicationResponse> all() {
        return applicationService.getAll();
    }
}