package com.hemadev.demo.repository;

import com.hemadev.demo.dtos.Genre;
import com.hemadev.demo.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface MovieRepo extends JpaRepository<Movie,Integer> {

    List<Movie> findByGenre(Genre genre);
}
