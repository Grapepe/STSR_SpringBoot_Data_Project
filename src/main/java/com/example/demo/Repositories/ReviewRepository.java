package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Review;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long>
{
    List<Review> findAllByGame_Id(Long gameId);

    List<Review> findAllByUser_Id(Long userId);

}
