package com.mtb.booking_service.entities;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(
    name = "seat_lock",
    uniqueConstraints = @UniqueConstraint(columnNames = {"showtime_id", "seat_id"})
)
@Getter @Setter @Builder
@NoArgsConstructor @AllArgsConstructor
public class SeatLock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long showtimeId;
    private Long seatId;
    private Long userId;
    private LocalDateTime lockExpiryTime;
}
