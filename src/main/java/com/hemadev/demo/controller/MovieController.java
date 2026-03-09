package com.hemadev.demo.controller;

import com.hemadev.demo.dtos.Genre;
import com.hemadev.demo.dtos.MovieDto;
import com.hemadev.demo.service.MovieService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@RequestMapping("/api/movies")
public class MovieController {


@Autowired
MovieService movieService;

    @GetMapping
    public List<MovieDto> getMovies(){
      return   movieService.getAll();
    }

    @GetMapping("{genre}")
    public List<MovieDto> getMovieGenre(@PathVariable Genre genre){
        return movieService.getAll(genre);
    }




}
