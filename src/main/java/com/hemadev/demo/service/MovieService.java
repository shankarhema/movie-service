package com.hemadev.demo.service;


import com.hemadev.demo.dtoMapper.EntityDtoMapper;
import com.hemadev.demo.dtos.Genre;
import com.hemadev.demo.dtos.MovieDto;
import com.hemadev.demo.repository.MovieRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    @Autowired
    private MovieRepo movieRepo;


    public List<MovieDto> getAll() {

        return movieRepo.findAll().stream().map(EntityDtoMapper::getAllMovies).toList();

    }

    public List<MovieDto> getAll(Genre genre) {
     return    movieRepo.findByGenre(genre).stream().map(EntityDtoMapper::getAllMovies).toList();
    }

}
