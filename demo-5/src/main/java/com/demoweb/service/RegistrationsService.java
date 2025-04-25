package com.demoweb.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.demoweb.entity.Registrations;
import com.demoweb.repository.RegistrationsRepository;

@Service
public class RegistrationsService {

	@Autowired
	private RegistrationsRepository registrationsRepository;
	
	public void saveRegistrations(Registrations registrations) {
		 registrationsRepository.save(registrations);
		 
	}

	public List<Registrations> getRegistration() {
		List<Registrations> registration=registrationsRepository.findAll();
		return registration;
	}

	public void deleteRegistration(long id) {
		
	registrationsRepository.deleteById(id);
	}
}
