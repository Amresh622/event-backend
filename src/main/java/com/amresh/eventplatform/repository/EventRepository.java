package com.amresh.eventplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.amresh.eventplatform.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}

