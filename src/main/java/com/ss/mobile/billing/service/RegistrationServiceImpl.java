package com.ss.mobile.billing.service;
 
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ss.mobile.billing.model.Registration;
import com.ss.mobile.billing.repository.RegistrationRepository;
 
@Service
public class RegistrationServiceImpl implements RegistrationService
{
    @Autowired
    private RegistrationRepository registrationRepository;
 
    @Override
    public List<Registration> findAllReaders()
    {
        return registrationRepository.findAll();
    }

	@Override
	public Registration save(Registration registration) {
		// TODO Auto-generated method stub
		return registrationRepository.save(registration);
	}
 
}
