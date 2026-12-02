package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Mechanic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MechanicRepository extends JpaRepository<Mechanic, Long>
{
    Optional<Mechanic> findByTitleIgnoreCase(String title);

    List<Mechanic> findByTitleContainingIgnoreCase(String title);

    boolean existsByTitle(String title);
}
