package com.Movie.Controller;

import com.Movie.DTO.MovieDTO;
import com.Movie.Service.OmdbClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    @Autowired
    OmdbClientService omdbClientService;

    @GetMapping("/Status")
    public String checkStatus() {
        return "Movies service up and running";
    }

    @GetMapping("/getMovieDetails")
    public ResponseEntity<MovieDTO> getMovieDetails(@RequestParam String title) {
        return ResponseEntity.ok(omdbClientService.getMovieDetails(title));
    }

}
