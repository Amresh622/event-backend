package com.amresh.eventplatform.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.amresh.eventplatform.entity.Registration;
import com.amresh.eventplatform.service.RegistrationService;

@RestController
@RequestMapping("/api/register")
@CrossOrigin("*")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/{eventId}")
    public Registration registerUser(@PathVariable Long eventId,
                                     @RequestBody Registration registration) {

        return registrationService.registerUser(eventId, registration);
    }
}

