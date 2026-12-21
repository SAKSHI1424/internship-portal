package com.innovatehive.portal.controller;

import com.innovatehive.portal.dto.ApplicationRequest;
import com.innovatehive.portal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {

    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @PostMapping
    public ResponseEntity<?> submit(@RequestBody ApplicationRequest req, Authentication auth) {
        try {
            return ResponseEntity.ok(applicationService.submit(auth.getName(), req));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/mine")
    public ResponseEntity<?> mine(Authentication auth) {
        return ResponseEntity.ok(applicationService.getMine(auth.getName()));
    }
}