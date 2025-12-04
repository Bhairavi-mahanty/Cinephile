package com.Movie.Repo;

import com.Movie.Entity.WatchlistEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WatchlistRepo extends JpaRepository<WatchlistEntity,Long> {

    public WatchlistEntity findByImdbId(String imdbId);
}
