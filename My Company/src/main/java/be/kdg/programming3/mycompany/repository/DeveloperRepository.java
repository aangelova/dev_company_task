package be.kdg.programming3.mycompany.repository;


import be.kdg.programming3.mycompany.domain.Developer;

import java.util.List;

public interface DeveloperRepository {
    List<Developer> getAllDevelopers();
    void addDeveloper(Developer developer);
    Developer getDeveloperById(int id);
    void deleteDeveloper(int id);


    List<Developer> findByCountryContainingIgnoreCase(String country);

    List<Developer> getDevelopersByIds(List<Integer> ids);

}
