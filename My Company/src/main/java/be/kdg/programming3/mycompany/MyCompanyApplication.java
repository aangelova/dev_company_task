package be.kdg.programming3.mycompany;

import be.kdg.programming3.mycompany.presentation.console.Presenter;
import be.kdg.programming3.mycompany.repository.DataFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;




@SpringBootApplication
public class MyCompanyApplication implements CommandLineRunner {

    @Autowired
    private DataFactory dataFactory;

    public static void main(String[] args) {
        SpringApplication.run(MyCompanyApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        dataFactory.seed();
    }
}
