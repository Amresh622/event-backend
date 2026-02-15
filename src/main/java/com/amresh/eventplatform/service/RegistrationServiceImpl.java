package com.amresh.eventplatform.service;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amresh.eventplatform.entity.Event;
import com.amresh.eventplatform.entity.Registration;
import com.amresh.eventplatform.exception.ResourceNotFoundException;
import com.amresh.eventplatform.repository.EventRepository;
import com.amresh.eventplatform.repository.RegistrationRepository;

@Service
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Override
    public Registration registerUser(Long eventId, Registration registration) {

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + eventId));

        long registeredCount = registrationRepository.countByEventId(eventId);

        if (registeredCount >= event.getTotalSeats()) {
            throw new RuntimeException("Seats are full!");
        }

        registration.setEvent(event);
        registration.setTicketNumber(UUID.randomUUID().toString());

        return registrationRepository.save(registration);
    }
}

