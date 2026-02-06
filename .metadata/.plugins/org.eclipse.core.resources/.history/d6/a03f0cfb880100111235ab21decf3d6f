package com.mtb.booking_service.scheduler;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.mtb.booking_service.repository.SeatLockRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class SeatLockCleaner {

    private final SeatLockRepository seatLockRepository;

    // 🔥 Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    @Transactional
    public void cleanExpiredLocks() {

        log.info("Running seat lock cleanup job");

        seatLockRepository.deleteByLockExpiryTimeBefore(
                LocalDateTime.now()
        );
    }
}
