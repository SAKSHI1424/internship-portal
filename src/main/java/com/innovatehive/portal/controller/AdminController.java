package com.innovatehive.portal.controller;

import com.innovatehive.portal.dto.ApplicationResponse;
import com.innovatehive.portal.dto.StatusUpdateRequest;
import com.innovatehive.portal.service.ApplicationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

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

    @PutMapping("/applications/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id,
                                          @RequestBody StatusUpdateRequest req) {
        try {
            return ResponseEntity.ok(applicationService.updateStatus(id, req.status()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }
}