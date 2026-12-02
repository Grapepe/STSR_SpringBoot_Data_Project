package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long>
{
    List<Favorite> findAllByGame_Title(String gameTitle);
}
