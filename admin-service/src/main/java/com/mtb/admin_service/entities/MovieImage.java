package com.mtb.admin_service.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "movie_images")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String imageUrl;

    /* ================= RELATION ================= */

    @OneToOne
    @JoinColumn(
            name = "movie_id",
            nullable = false,
            unique = true
    )
    private Movie movie;
}
