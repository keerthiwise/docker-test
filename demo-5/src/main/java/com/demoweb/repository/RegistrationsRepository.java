package com.demoweb.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demoweb.entity.Registrations;

public interface RegistrationsRepository extends JpaRepository<Registrations, Long> {

}
