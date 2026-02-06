package com.mtb.booking_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mtb.booking_service.entities.Booking;

public interface BookingRepository
        extends JpaRepository<Booking, Long> {
	List<Booking> findByUserId(Long userId);
	Optional<Booking> findByIdAndUserId(Long id, Long userId);
}
