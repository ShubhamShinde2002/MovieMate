package com.mtb.admin_service.controller;

import com.mtb.admin_service.dto.request.MovieImageRequestDTO;
import com.mtb.admin_service.service.ImageService;
import com.mtb.admin_service.utils.BaseResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/admin/movies")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class ImageController {

    private final ImageService imageService;

    /* ================= UPLOAD / UPDATE IMAGE ================= */

    @PostMapping("/url")
    public ResponseEntity<BaseResponse> uploadMovieImageByUrl(
            @RequestBody MovieImageRequestDTO dto
    ) {
        BaseResponse response =
                imageService.uploadMovieImageByUrl(dto);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }


    /* ================= GET IMAGE ================= */

    @GetMapping("/{movieId}/image")
    public ResponseEntity<BaseResponse> getMovieImage(
            @PathVariable Long movieId
    ) {
        BaseResponse response =
                imageService.getMovieImage(movieId);

        return ResponseEntity
                .status(response.getStatus().getStatusCode())
                .body(response);
    }
}
