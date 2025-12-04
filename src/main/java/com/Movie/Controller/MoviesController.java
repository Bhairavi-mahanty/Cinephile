package com.Movie.Controller;

import com.Movie.DTO.MovieDTO;
import com.Movie.DTO.WatchListResponse;
import com.Movie.Service.OmdbClientService;
import com.Movie.Service.WatchListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    @Autowired
    OmdbClientService omdbClientService;
    @Autowired
    WatchListService watchListService;

    @GetMapping("/Status")
    public String checkStatus() {
        return "Movies service up and running";
    }

    @GetMapping("/getMovieDetails")
    public ResponseEntity<MovieDTO> getMovieDetails(@RequestParam String title) {
        return ResponseEntity.ok(omdbClientService.getMovieDetails(title));
    }
    @PostMapping("/addMovieToWatchList")
    public ResponseEntity<String> addMovie(@RequestParam String title) {
        return new ResponseEntity(watchListService.addToWatchList(title), HttpStatus.CREATED);
    }

    @GetMapping("/getWatchList")
    public ResponseEntity<List<WatchListResponse>> getWatchList() {
        return ResponseEntity.ok(watchListService.getWatchList());
    }

}
