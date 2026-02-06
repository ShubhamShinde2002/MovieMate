package com.mtb.booking_service.repository;

import com.mtb.booking_service.entities.SeatLock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface SeatLockRepository extends JpaRepository<SeatLock, Long> {

    Optional<SeatLock> findByShowtimeIdAndSeatId(Long showtimeId, Long seatId);

    List<SeatLock> findByLockExpiryTimeBefore(LocalDateTime time);

    List<SeatLock> findAllByShowtimeId(Long showtimeId);
    void deleteByLockExpiryTimeBefore(LocalDateTime time);
}
