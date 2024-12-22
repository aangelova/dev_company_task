package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
import be.kdg.programming3.mycompany.repository.GameDeveloperRepository;
import be.kdg.programming3.mycompany.repository.JDBC.GameDeveloperJdbcRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Profile({"dev","prod"})

public class DeveloperServiceImpl implements DeveloperService {
    private final DeveloperRepository developerRepository;
    private final GameDeveloperRepository gameDeveloperRepository;

    @Autowired
    public DeveloperServiceImpl(DeveloperRepository developerRepository, GameDeveloperRepository gameDeveloperRepository) {
        this.developerRepository = developerRepository;
        this.gameDeveloperRepository = gameDeveloperRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.getAllDevelopers();
    }

    @Override
    public void addDeveloper(Developer developer) {
        developerRepository.addDeveloper(developer);
    }

    @Override
    public void addGameToDeveloper(int developerId, int gameId) {
        gameDeveloperRepository.addGameToDeveloper(developerId, gameId);
    }

    @Override
    public void removeGameFromDeveloper(int developerId, int gameId) {
        gameDeveloperRepository.removeGameFromDeveloper(developerId, gameId);
    }

    @Override
    public Developer getDeveloperById(int id) {
        return developerRepository.getDeveloperById(id);
    }

    @Override
    @Transactional // Add this annotation
    public void deleteDeveloper(int id) {
        developerRepository.deleteDeveloper(id);
    }


    @Override
    public List<Developer> searchDevelopersByCountry(String country) {
        return developerRepository.findByCountryContainingIgnoreCase(country);
    }


}
