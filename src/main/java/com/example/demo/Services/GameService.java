package com.example.demo.Services;

import com.example.demo.Entities.GameEntities.Company;
import com.example.demo.Entities.GameEntities.Game;
import com.example.demo.Repositories.CompanyRepository;
import com.example.demo.Repositories.GameRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class GameService
{
    private final GameRepository gameRepository;
    private final CompanyRepository companyRepository;

    public List<Game> getAllGames()
    {
        return gameRepository.findAll();
    }

    public Game getGameById(Long id)
    {
        return gameRepository.findById(id).
                              orElseThrow(() -> new EntityNotFoundException("Game with id " + id + " not found"));
    }

    public Game createGame(String title, String description, Integer releaseYear, Long companyId)
    {
        Company company = companyRepository.findById(companyId).
                                            orElseThrow(() -> new EntityNotFoundException("Company with id " + companyId + "not found"));


        Game newGame = new Game(title, description, releaseYear, company);
        return gameRepository.save(newGame);
    }


    @Transactional
    public Game updateGame(Long gameId, String newTitle, String newDescription, Integer anotherReleaseYear, Long otherCompanyId)
    {
        Game gameForUpdate = getGameById(gameId);

        Company company = companyRepository.findById(otherCompanyId).
                orElseThrow(() -> new EntityNotFoundException("Company with id " + otherCompanyId + "not found"));

        gameForUpdate.setTitle(newTitle);
        gameForUpdate.setDescription(newDescription);
        gameForUpdate.setReleaseYear(anotherReleaseYear);
        gameForUpdate.setCompany(company);

        return gameRepository.save(gameForUpdate);
    }


    @Transactional
    public void deleteGame(Long deleteId)
    {
        Game game = getGameById(deleteId);
        gameRepository.delete(game);
    }
}
