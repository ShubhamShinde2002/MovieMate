package com.mtb.admin_service.service;

import com.mtb.admin_service.dto.request.*;
import com.mtb.admin_service.utils.BaseResponse;

import java.util.List;

public interface AdminService {

    /* ================= MOVIE ================= */
    BaseResponse createMovie(MovieRequestDTO request);
    BaseResponse getAllMovies();
    BaseResponse getMovieById(Long id);

    /* ================= THEATRE ================= */
    BaseResponse createTheatre(TheatreRequestDTO request);
    BaseResponse getAllTheatres();

    /* ================= SHOWTIME ================= */
    BaseResponse createShowtime(ShowtimeRequestDTO request);
    BaseResponse getShowtimesByMovie(Long movieId);

    /* ================= SEAT ================= */
    BaseResponse createSeats(Long showtimeId, List<SeatRequestDTO> request);
    BaseResponse getSeatsByShowtime(Long showtimeId);
    BaseResponse getSeatById(Long seatId);

}
