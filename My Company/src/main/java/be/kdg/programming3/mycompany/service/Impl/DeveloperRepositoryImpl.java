package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@Profile("default")
public class DeveloperRepositoryImpl implements DeveloperRepository {


    private final DataFactory dataFactory;

    @Autowired
    public DeveloperRepositoryImpl(DataFactory dataFactory) {
        this.dataFactory = dataFactory;
        System.out.println("DeveloperRepositoryImpl instantiated");

    }

    public List<Developer> getAllDevelopers() {
        System.out.println("Repository found developers: " + dataFactory.getDevelopers().size());
        return dataFactory.getDevelopers();
    }





    @Override
    public void addDeveloper(Developer developer) {
        DataFactory.developers.add(developer);
    }

}
