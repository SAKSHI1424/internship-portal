package com.innovatehive.portal.repository;

import com.innovatehive.portal.entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByUserEmail(String email);
    boolean existsByUserEmail(String email);
}