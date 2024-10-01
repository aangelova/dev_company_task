package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    @Override
    public List<Developer> getAllDevelopers() {
        return DataFactory.developers;
    }

    @Override
    public void addDeveloper(Developer developer) {
        DataFactory.developers.add(developer);
    }
}

