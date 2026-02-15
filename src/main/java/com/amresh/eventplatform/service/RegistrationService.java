package com.amresh.eventplatform.service;

import com.amresh.eventplatform.entity.Registration;

public interface RegistrationService {

    Registration registerUser(Long eventId, Registration registration);
}

