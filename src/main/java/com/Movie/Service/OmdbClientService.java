package com.Movie.Service;

import com.Movie.DTO.MovieDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OmdbClientService {

    @Value("${omdb.api.key}")

    private String omdbApiKey;
    private static final String omdbApiUrl = "http://www.omdbapi.com/";
    @Autowired
    RestTemplate restTemplate;

    public MovieDTO getMovieDetails(String title) {
        String url = omdbApiUrl + "?apikey=" + omdbApiKey + "&t=" + title;
        MovieDTO movieDTO=restTemplate.getForObject(url, MovieDTO.class);
        return movieDTO;

    }


}
