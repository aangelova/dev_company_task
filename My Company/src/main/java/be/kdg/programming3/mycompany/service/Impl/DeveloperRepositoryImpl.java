package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.repository.DataFactory;

import java.util.List;

public class DeveloperRepositoryImpl {
    public List<Developer> getAllDevelopers() {
        return DataFactory.developers;
    }

    public void addDeveloper(Developer developer) {
        DataFactory.developers.add(developer);
    }
}
