package com.mtb.admin_service.service.impl;

import com.mtb.admin_service.dto.request.*;
import com.mtb.admin_service.dto.response.*;
import com.mtb.admin_service.entities.*;
import com.mtb.admin_service.repository.*;
import com.mtb.admin_service.service.AdminService;
import com.mtb.admin_service.utils.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.mtb.admin_service.utils.GsUtils.error;

@Service
@RequiredArgsConstructor
@Transactional
public class AdminServiceImpl implements AdminService {
private final MovieImageRepository movieImageRepository;
    private final MovieRepository movieRepository;
    private final TheatreRepository theatreRepository;
    private final ShowtimeRepository showtimeRepository;
    private final SeatRepository seatRepository;

    /* ================= MOVIE ================= */

    @Override
    public BaseResponse createMovie(MovieRequestDTO dto) {

        Movie movie = Movie.builder()
                .title(dto.getTitle())
                .genre(dto.getGenre())
                .duration(dto.getDuration())
                .releaseDate(dto.getReleaseDate())
                .status(MovieStatus.valueOf(dto.getStatus()))
                .build();

        MovieResponseDTO response =
                mapMovie(movieRepository.save(movie));

        return GsUtils.getBaseResponse(HttpStatus.CREATED, response);
    }
    @Override
    public BaseResponse getAllMovies() {

        List<Movie> movies = movieRepository.findAll();

        List<MovieResponseDTO> response =
                movies.stream()
                        .map(movie -> {

                            // 🔥 Fetch image for this movie
                            String imageUrl =
                                    movieImageRepository
                                            .findByMovie(movie)
                                            .map(MovieImage::getImageUrl)
                                            .orElse(null);

                            // existing mapper + add image
                            MovieResponseDTO dto = mapMovie(movie);

                            dto.setImageUrl(imageUrl);   // 👈 ADD THIS LINE

                            return dto;

                        })
                        .toList();

        return GsUtils.getBaseResponse(
                HttpStatus.OK,
                response
        );
    }



//    @Override
//    public BaseResponse getAllMovies() {
//
//        List<MovieResponseDTO> movies =
//                movieRepository.findAll()
//                        .stream()
//                        .map(this::mapMovie)
//                        .toList();
//
//        return GsUtils.getBaseResponse(HttpStatus.OK, movies);
//    }

    @Override
    public BaseResponse getMovieById(Long id) {

        return movieRepository.findById(id)
                .map(movie ->
                        GsUtils.getBaseResponse(
                                HttpStatus.OK,
                                mapMovie(movie)
                        ))
                .orElseGet(() ->
                        error(
                                HttpStatus.NOT_FOUND,
                                ErrorCode.NO_DATA_FOUND,
                                Errors.ERROR_TYPE.ADMIN
                        ));
    }

    /* ================= THEATRE ================= */

    @Override
    public BaseResponse createTheatre(TheatreRequestDTO dto) {

        Theatre theatre = Theatre.builder()
                .name(dto.getName())
                .city(dto.getCity())
                .status(TheatreStatus.valueOf(dto.getStatus()))
                .build();

        TheatreResponseDTO response =
                mapTheatre(theatreRepository.save(theatre));

        return GsUtils.getBaseResponse(HttpStatus.CREATED, response);
    }

    @Override
    public BaseResponse getAllTheatres() {

        List<TheatreResponseDTO> theatres =
                theatreRepository.findAll()
                        .stream()
                        .map(this::mapTheatre)
                        .toList();

        return GsUtils.getBaseResponse(HttpStatus.OK, theatres);
    }

    /* ================= SHOWTIME ================= */

    @Override
    public BaseResponse createShowtime(ShowtimeRequestDTO dto) {

        Showtime showtime = Showtime.builder()
                .movieId(dto.getMovieId())
                .theatreId(dto.getTheatreId())
                .startTime(dto.getStartTime())
                .endTime(dto.getEndTime())
                .price(dto.getPrice())
                .build();

        ShowtimeResponseDTO response =
                mapShowtime(showtimeRepository.save(showtime));

        return GsUtils.getBaseResponse(HttpStatus.CREATED, response);
    }

    @Override
    public BaseResponse getShowtimesByMovie(Long movieId) {

        List<ShowtimeResponseDTO> showtimes =
                showtimeRepository.findByMovieId(movieId)
                        .stream()
                        .map(this::mapShowtime)
                        .toList();

        return GsUtils.getBaseResponse(HttpStatus.OK, showtimes);
    }

    /* ================= SEAT ================= */

    @Override
    public BaseResponse createSeats(
            Long showtimeId,
            List<SeatRequestDTO> seatDtos) {

        List<Seat> seats =
                seatDtos.stream()
                        .map(dto -> Seat.builder()
                                .showtimeId(showtimeId)
                                .seatNumber(dto.getSeatNumber())
                                .seatType(SeatType.valueOf(dto.getSeatType()))
                                .isAvailable(true)
                                .build())
                        .toList();

        List<SeatResponseDTO> response =
                seatRepository.saveAll(seats)
                        .stream()
                        .map(this::mapSeat)
                        .toList();

        return GsUtils.getBaseResponse(HttpStatus.CREATED, response);
    }
    @Override
    public BaseResponse getSeatById(Long seatId) {

        var seat = seatRepository.findById(seatId)
                .orElseThrow(() ->
                        new RuntimeException("Seat not found"));

        var response = SeatResponseDTO.builder()
                .id(seat.getId())
                .seatNumber(seat.getSeatNumber())
                .isAvailable(seat.getIsAvailable())
                .build();

        return GsUtils.getBaseResponse(
                HttpStatus.OK,
                response
        );
    }


    @Override
    public BaseResponse getSeatsByShowtime(Long showtimeId) {

        List<SeatResponseDTO> seats =
                seatRepository.findByShowtimeId(showtimeId)
                        .stream()
                        .map(this::mapSeat)
                        .toList();

        return GsUtils.getBaseResponse(HttpStatus.OK, seats);
    }

    /* ================= MAPPERS ================= */

    private MovieResponseDTO mapMovie(Movie movie) {
        return MovieResponseDTO.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .duration(movie.getDuration())
                .releaseDate(movie.getReleaseDate())
                .status(movie.getStatus().name())
                .build();
    }

    private TheatreResponseDTO mapTheatre(Theatre theatre) {
        return TheatreResponseDTO.builder()
                .id(theatre.getId())
                .name(theatre.getName())
                .city(theatre.getCity())
                .status(theatre.getStatus().name())
                .build();
    }

    private ShowtimeResponseDTO mapShowtime(Showtime showtime) {
        return ShowtimeResponseDTO.builder()
                .id(showtime.getId())
                .movieId(showtime.getMovieId())
                .theatreId(showtime.getTheatreId())
                .startTime(showtime.getStartTime())
                .endTime(showtime.getEndTime())
                .price(showtime.getPrice())
                .build();
    }

    private SeatResponseDTO mapSeat(Seat seat) {
        return SeatResponseDTO.builder()
                .id(seat.getId())
                .showtimeId(seat.getShowtimeId())
                .seatNumber(seat.getSeatNumber())
                .seatType(seat.getSeatType().name())
                .isAvailable(seat.getIsAvailable())
                .build();
    }
}
