package com.mtb.admin_service.service.impl;

import com.mtb.admin_service.dto.request.MovieImageRequestDTO;
import com.mtb.admin_service.dto.response.MovieImageResponseDTO;
import com.mtb.admin_service.entities.Movie;
import com.mtb.admin_service.entities.MovieImage;
import com.mtb.admin_service.repository.MovieImageRepository;
import com.mtb.admin_service.repository.MovieRepository;
import com.mtb.admin_service.service.ImageService;
import com.mtb.admin_service.utils.BaseResponse;
import com.mtb.admin_service.utils.GsUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {

    private final MovieRepository movieRepository;
    private final MovieImageRepository movieImageRepository;

    private static final String UPLOAD_DIR = "uploads/movies/";


    @Override
    public BaseResponse uploadMovieImageByUrl(MovieImageRequestDTO dto) {

        Movie movie = movieRepository.findById(dto.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        MovieImage movieImage =
                movieImageRepository.findByMovie(movie)
                        .orElse(MovieImage.builder().movie(movie).build());

        movieImage.setImageUrl(dto.getImageUrl());

        movieImageRepository.save(movieImage);

        return GsUtils.getBaseResponse(
                HttpStatus.OK,
                "Image URL saved successfully"
        );
    }

    @Override
    public BaseResponse getMovieImage(Long movieId) {

        Movie movie = movieRepository.findById(movieId)
                .orElseThrow(() -> new RuntimeException("Movie not found"));

        return movieImageRepository.findByMovie(movie)
                .map(image -> GsUtils.getBaseResponse(
                        HttpStatus.OK,
                        MovieImageResponseDTO.builder()
                                .id(image.getId())
                                .movieId(movieId)
                                .imageUrl(image.getImageUrl())
                                .build()
                ))
                .orElseGet(() ->
                        GsUtils.getBaseResponse(
                                HttpStatus.NOT_FOUND,
                                "Movie image not found"
                        )
                );
    }
}
