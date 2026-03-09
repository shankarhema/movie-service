package com.hemadev.demo.dtoMapper;

import com.hemadev.demo.dtos.MovieDto;
import com.hemadev.demo.entity.Movie;

public class EntityDtoMapper {

    public static MovieDto getAllMovies(Movie movie){
        return  MovieDto.builder().id(movie.getId())
                        .title(movie.getTitle()).releaseYear(movie.getReleaseYear())
                .genre(movie.getGenre()).build();


    }

}
