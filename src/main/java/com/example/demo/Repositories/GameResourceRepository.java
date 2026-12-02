package com.example.demo.Repositories;

import com.example.demo.Entities.Assets.GameResource;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameResourceRepository extends JpaRepository<GameResource, Long>
{

}
