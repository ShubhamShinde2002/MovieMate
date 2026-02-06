package com.mtb.admin_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mtb.admin_service.entities.Movie;

public interface MovieRepository extends JpaRepository<Movie, Long> {}
