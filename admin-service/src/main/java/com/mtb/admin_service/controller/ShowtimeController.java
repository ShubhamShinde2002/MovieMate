package com.mtb.admin_service.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mtb.admin_service.dto.request.ShowtimeRequestDTO;
import com.mtb.admin_service.service.AdminService;
import com.mtb.admin_service.utils.BaseResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/showtimes")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ShowtimeController {

    private final AdminService adminService;

    @PostMapping
    public ResponseEntity<BaseResponse> createShowtime(
            @RequestBody @Valid ShowtimeRequestDTO request) {

        BaseResponse response = adminService.createShowtime(request);
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    @GetMapping("/movie/{movieId}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getShowtimesByMovie(
            @PathVariable Long movieId) {

        BaseResponse response = adminService.getShowtimesByMovie(movieId);
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
}
