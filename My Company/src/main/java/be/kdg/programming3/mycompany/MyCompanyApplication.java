package be.kdg.programming3.mycompany;

import be.kdg.programming3.mycompany.presentation.Presenter;
import be.kdg.programming3.mycompany.repository.DataFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyCompanyApplication implements CommandLineRunner {

    private final Presenter presenter;

    @Autowired
    public MyCompanyApplication(Presenter presenter) {
        this.presenter = presenter;
    }

    public static void main(String[] args) {
        SpringApplication.run(MyCompanyApplication.class, args);
    }

    @Override
    public void run(String... args) {
        DataFactory.seed();
        presenter.run();
    }
}

