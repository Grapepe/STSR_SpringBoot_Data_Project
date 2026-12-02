package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Game;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface GameRepository extends JpaRepository<Game, Long>
{
   Optional<Game> findFirstByTitleIgnoreCase(String title);

   List<Game> findByTitleIgnoreCase(String title);
   List<Game> findByTitleContainingIgnoreCase(String title);

   List<Game> findByCompany_NameContainingIgnoreCase(String companyName);

   List<Game> findByReleaseYear(Integer releaseYear);
   List<Game> findByReleaseYearBetween(Integer releaseYearAfter, Integer releaseYearBefore);
   List<Game> findByReleaseYearIn(List<Integer> years);
   Page<Game> findAllByOrderByReleaseYearDesc(Pageable pageable);
   boolean existsByTitleIgnoreCase(String title);
}
