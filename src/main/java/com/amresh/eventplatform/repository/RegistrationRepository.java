package com.amresh.eventplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amresh.eventplatform.entity.Registration;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    long countByEventId(Long eventId);
}

