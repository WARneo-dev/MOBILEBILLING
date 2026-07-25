package com.ss.mobile.billing.service;

import java.util.List;
import java.util.Optional;

import com.ss.mobile.billing.model.Registration;
import com.ss.mobile.billing.model.User;

/**
 * @author Satyanarayana.N
 * @date 2020-04-11
 * @time 11:40
 */
public interface RegistrationService
{
  
    List<Registration> findAllReaders();
 
    Registration save(Registration registration);
}
