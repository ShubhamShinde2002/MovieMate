package com.mtb.admin_service.controller;

import com.mtb.admin_service.dto.request.TheatreRequestDTO;
import com.mtb.admin_service.service.AdminService;
import com.mtb.admin_service.utils.BaseResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/admin/theatres")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class TheatreController {

    private final AdminService adminService;

    @PostMapping
    public ResponseEntity<BaseResponse> createTheatre(
            @RequestBody @Valid TheatreRequestDTO request) {

        BaseResponse response = adminService.createTheatre(request);
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<BaseResponse> getAllTheatres() {

        BaseResponse response = adminService.getAllTheatres();
        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
}
