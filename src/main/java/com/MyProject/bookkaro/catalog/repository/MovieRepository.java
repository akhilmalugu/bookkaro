package com.MyProject.bookkaro.catalog.repository;


import com.MyProject.bookkaro.catalog.domain.Movie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<Movie, Long> {

    boolean existsByTitleIgnoreCaseAndLanguageIgnoreCase(String title, String language);
}