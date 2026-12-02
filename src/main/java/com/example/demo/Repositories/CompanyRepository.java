package com.example.demo.Repositories;

import com.example.demo.Entities.GameEntities.Company;
import com.example.demo.Entities.GameEntities.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    @Override
    Optional<Company> findById(Long id);

    List<Company> findCompaniesByCountry(String country);

    /**
     * @param game
     * @return country
     */
    Optional<Company> findCompanyByGame(Game game);

    List<Company> findTop();
}
