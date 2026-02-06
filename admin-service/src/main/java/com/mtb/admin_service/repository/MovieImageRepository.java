package com.mtb.admin_service.repository;

import com.mtb.admin_service.entities.Movie;
import com.mtb.admin_service.entities.MovieImage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovieImageRepository extends JpaRepository<MovieImage, Long> {

    Optional<MovieImage> findByMovie(Movie movie);

}
