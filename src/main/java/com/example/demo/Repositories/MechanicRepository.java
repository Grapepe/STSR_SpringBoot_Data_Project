package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Mechanic;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MechanicRepository extends JpaRepository<Mechanic, Long>
{

    @Override
    Optional<Mechanic> findById(Long id);


    boolean existsByTitle();
}
