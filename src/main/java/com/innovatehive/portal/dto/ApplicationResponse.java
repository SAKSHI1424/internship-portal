package com.innovatehive.portal.dto;

import java.time.LocalDateTime;

public record ApplicationResponse(Long id, String applicantName, String applicantEmail,
                                  String domain, String college, String skills,
                                  String resumeLink, String status, LocalDateTime submittedAt) {}