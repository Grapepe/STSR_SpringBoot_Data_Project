package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Company;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {

    List<Company> findByCountryIgnoreCase(String country);

    Optional<Company> findByGames_Id(Long gameId);

    List<Company> findTop5ByOrderByNameAsc();
}
