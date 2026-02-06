package com.mtb.admin_service.service;

import com.mtb.admin_service.dto.request.MovieImageRequestDTO;
import com.mtb.admin_service.utils.BaseResponse;
import org.springframework.web.multipart.MultipartFile;

public interface ImageService {

    BaseResponse uploadMovieImageByUrl(MovieImageRequestDTO dto);


    BaseResponse getMovieImage(Long movieId);
}
