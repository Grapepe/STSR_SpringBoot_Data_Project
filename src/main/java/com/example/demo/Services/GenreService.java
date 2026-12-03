package com.example.demo.Services;

import com.example.demo.Entities.GameEntities.Genre;
import com.example.demo.Repositories.GenreRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GenreService
{
    private GenreRepository genreRepository;

    public List<Genre> getAllGenres()
    {
        return genreRepository.findAll();
    }
}
