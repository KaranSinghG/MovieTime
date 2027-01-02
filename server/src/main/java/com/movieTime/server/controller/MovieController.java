package com.movieTime.server.controller;

import com.movieTime.server.dto.MovieRequest;
import com.movieTime.server.entity.Movie;
import com.movieTime.server.repository.MovieRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository movieRepository;

    public MovieController(MovieRepository movieRepository){
        this.movieRepository = movieRepository;
    }

    @GetMapping
    public List<Movie> getMovies(){
        return movieRepository.findAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public List<Movie> addMovies(@RequestBody List<@Valid MovieRequest> requests){
        List<Movie> movies = new ArrayList<>();
        for(MovieRequest movie:requests){
            Movie m = new Movie();
            m.setTitle(movie.title());
            m.setReleaseYear(movie.releaseYear());
            m.setWatched(movie.watched() != null && movie.watched());
            movies.add(m);
        }
        return movieRepository.saveAll(movies);
    }
}
