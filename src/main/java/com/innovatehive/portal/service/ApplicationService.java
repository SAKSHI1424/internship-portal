package com.innovatehive.portal.service;

import com.innovatehive.portal.dto.ApplicationRequest;
import com.innovatehive.portal.dto.ApplicationResponse;
import com.innovatehive.portal.entity.Application;
import com.innovatehive.portal.entity.Status;
import com.innovatehive.portal.entity.User;
import com.innovatehive.portal.repository.ApplicationRepository;
import com.innovatehive.portal.repository.UserRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;

    public ApplicationService(ApplicationRepository applicationRepository,
                              UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
    }

    public ApplicationResponse submit(String email, ApplicationRequest req) {
        if (applicationRepository.existsByUserEmail(email)) {
            throw new IllegalStateException("You have already submitted an application");
        }
        User user = userRepository.findByEmail(email).orElseThrow();
        Application app = new Application();
        app.setUser(user);
        app.setDomain(req.domain());
        app.setCollege(req.college());
        app.setSkills(req.skills());
        app.setResumeLink(req.resumeLink());
        try {
            return toResponse(applicationRepository.save(app));
        } catch (DataIntegrityViolationException e) {
            throw new IllegalStateException("You have already submitted an application");
        }
    }

    public List<ApplicationResponse> getMine(String email) {
        return applicationRepository.findByUserEmail(email)
                .stream().map(this::toResponse).toList();
    }

    public List<ApplicationResponse> getAll() {
        return applicationRepository.findAll()
                .stream().map(this::toResponse).toList();
    }

    public ApplicationResponse updateStatus(Long id, String status) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));
        try {
            app.setStatus(Status.valueOf(status));
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException("Invalid status");
        }
        return toResponse(applicationRepository.save(app));
    }

    public ApplicationResponse toResponse(Application a) {
        return new ApplicationResponse(a.getId(), a.getUser().getFullName(),
                a.getUser().getEmail(), a.getDomain(), a.getCollege(), a.getSkills(),
                a.getResumeLink(), a.getStatus().name(), a.getSubmittedAt());
    }
}