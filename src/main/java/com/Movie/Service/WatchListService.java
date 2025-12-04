package com.Movie.Service;


import com.Movie.DTO.MovieDTO;
import com.Movie.DTO.WatchListResponse;
import com.Movie.Entity.WatchlistEntity;
import com.Movie.Repo.WatchlistRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WatchListService {

    @Autowired
    WatchlistRepo watchlistRepo;
    @Autowired
    OmdbClientService omdbClientService;

    public String addToWatchList(String title) {
        WatchlistEntity watchlistEntity = new WatchlistEntity();

        MovieDTO movieDTO = omdbClientService.getMovieDetails(title);

        WatchlistEntity CheckMovie = watchlistRepo.findByImdbId(movieDTO.getImdbId());
             if(CheckMovie != null) {
                 throw new RuntimeException("Movie already exists in WatchList");
             }
        watchlistEntity.setImdbId(movieDTO.getImdbId());
        watchlistEntity.setTitle(movieDTO.getTitle());
        watchlistEntity.setRating(0);
        watchlistEntity.setDirector(movieDTO.getDirector());
        watchlistEntity.setLanguage(movieDTO.getLanguage());
        watchlistRepo.save(watchlistEntity);
        return "Movie added to watchlist";
    }

    public List<WatchListResponse> getWatchList() {
        List<WatchlistEntity> watchlistEntities = watchlistRepo.findAll();
        return watchlistEntities.stream().map(watchlistEntity -> {
            WatchListResponse watchListResponse = new WatchListResponse();
            watchListResponse.setId(watchlistEntity.getId());
            watchListResponse.setImdbId(watchlistEntity.getImdbId());
            watchListResponse.setTitle(watchlistEntity.getTitle());
            watchListResponse.setDirector(watchlistEntity.getDirector());
            watchListResponse.setLanguage(watchlistEntity.getLanguage());
            watchListResponse.setRating(watchlistEntity.getRating());
            return watchListResponse;
        }).toList();
    }
}
