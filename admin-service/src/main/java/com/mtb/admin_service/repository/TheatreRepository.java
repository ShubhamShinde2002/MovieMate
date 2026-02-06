package com.mtb.admin_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mtb.admin_service.entities.Theatre;

public interface TheatreRepository extends JpaRepository<Theatre, Long> {}