package be.kdg.programming3.mycompany.service.Impl;

import be.kdg.programming3.mycompany.domain.Developer;
<<<<<<< HEAD
import be.kdg.programming3.mycompany.repository.DataFactory;
import be.kdg.programming3.mycompany.service.DeveloperService;
=======
import be.kdg.programming3.mycompany.repository.DeveloperRepository;
import be.kdg.programming3.mycompany.service.DeveloperService;
import org.springframework.beans.factory.annotation.Autowired;
>>>>>>> 2b72c40 (week 5)
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeveloperServiceImpl implements DeveloperService {

<<<<<<< HEAD
    @Override
    public List<Developer> getAllDevelopers() {
        return DataFactory.developers;
    }

    @Override
    public void addDeveloper(Developer developer) {
        DataFactory.developers.add(developer);
    }
}

=======
    private final DeveloperRepository developerRepository;

    @Autowired
    public DeveloperServiceImpl(DeveloperRepository developerRepository) {
        this.developerRepository = developerRepository;
    }

    @Override
    public List<Developer> getAllDevelopers() {
        return developerRepository.getAllDevelopers();
    }


    @Override
    public void addDeveloper(Developer developer) {
        developerRepository.addDeveloper(developer);
    }
}
>>>>>>> 2b72c40 (week 5)
