package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Platform;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlatformRepository extends JpaRepository<Platform, Long>
{
    List<Platform> findByPlatformNameContainingIgnoreCase(String title);
}
