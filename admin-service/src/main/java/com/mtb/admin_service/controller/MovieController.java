package com.mtb.admin_service.controller;

import com.mtb.admin_service.dto.request.MovieRequestDTO;
import com.mtb.admin_service.service.AdminService;
import com.mtb.admin_service.utils.BaseResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/movies")
@RequiredArgsConstructor
public class MovieController {

    private final AdminService adminService;

    /* ================= CREATE MOVIE ================= */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BaseResponse> createMovie(
            @RequestBody @Valid MovieRequestDTO request) {

        BaseResponse response = adminService.createMovie(request);
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ================= GET ALL MOVIES ================= */
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getAllMovies() {

        BaseResponse response = adminService.getAllMovies();
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    /* ================= GET MOVIE BY ID ================= */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getMovieById(@PathVariable Long id) {

        BaseResponse response = adminService.getMovieById(id);
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
}
