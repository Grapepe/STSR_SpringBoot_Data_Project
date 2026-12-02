package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, Long>
{
    Optional<Genre> findByTitleIgnoreCase(String name);

    List<Genre> findByTitleContainingIgnoreCase(String title);

    boolean existsByTitleIgnoreCase(String name);
}
