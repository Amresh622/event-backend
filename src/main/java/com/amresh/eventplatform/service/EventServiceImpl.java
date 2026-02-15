package com.amresh.eventplatform.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.amresh.eventplatform.entity.Event;
import com.amresh.eventplatform.exception.ResourceNotFoundException;
import com.amresh.eventplatform.repository.EventRepository;
import com.amresh.eventplatform.repository.RegistrationRepository;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    // Create Event
    @Override
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    // Get All Events (WITH Remaining Seats Calculation)
    @Override
    public List<Event> getAllEvents() {

        List<Event> events = eventRepository.findAll();

        for (Event event : events) {
            long registeredCount = registrationRepository.countByEventId(event.getId());

            int remainingSeats = event.getTotalSeats() - (int) registeredCount;

            // Avoid negative seats
            event.setTotalSeats(Math.max(remainingSeats, 0));
        }

        return events;
    }

    // Get Event By ID
    @Override
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }

    // Update Event
    @Override
    public Event updateEvent(Long id, Event updatedEvent) {

        Event existingEvent = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));

        existingEvent.setTitle(updatedEvent.getTitle());
        existingEvent.setDescription(updatedEvent.getDescription());
        existingEvent.setEventDate(updatedEvent.getEventDate());
        existingEvent.setLocation(updatedEvent.getLocation());
        existingEvent.setTotalSeats(updatedEvent.getTotalSeats());

        return eventRepository.save(existingEvent);
    }

    // Delete Event
    @Override
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));

        eventRepository.delete(event);
    }
}
