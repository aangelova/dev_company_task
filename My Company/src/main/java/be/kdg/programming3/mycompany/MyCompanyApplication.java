package be.kdg.programming3.mycompany;

<<<<<<< HEAD
import be.kdg.programming3.mycompany.presentation.Presenter;
=======
import be.kdg.programming3.mycompany.presentation.console.Presenter;
>>>>>>> 2b72c40 (week 5)
import be.kdg.programming3.mycompany.repository.DataFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

<<<<<<< HEAD
@SpringBootApplication
public class MyCompanyApplication implements CommandLineRunner {

    private final Presenter presenter;

    @Autowired
    public MyCompanyApplication(Presenter presenter) {
        this.presenter = presenter;
    }
=======
//@SpringBootApplication
//public class MyCompanyApplication implements CommandLineRunner {
//
//    private final Presenter presenter;
//
//    @Autowired
//    public MyCompanyApplication(Presenter presenter) {
//        this.presenter = presenter;
//    }
//
//    public static void main(String[] args) {
//        SpringApplication.run(MyCompanyApplication.class, args);
//    }
//
//    @Override
//    public void run(String... args) {
//        DataFactory.seed();
//        presenter.run();
//    }
//}


//@SpringBootApplication
//public class MyCompanyApplication {
//
//    public static void main(String[] args) {
//        DataFactory.seed();  // Populate the data before starting the web application
//        SpringApplication.run(MyCompanyApplication.class, args);
//    }
//}


@SpringBootApplication
public class MyCompanyApplication implements CommandLineRunner {

    @Autowired
    private DataFactory dataFactory;
>>>>>>> 2b72c40 (week 5)

    public static void main(String[] args) {
        SpringApplication.run(MyCompanyApplication.class, args);
    }

    @Override
<<<<<<< HEAD
    public void run(String... args) {
        DataFactory.seed();
        presenter.run();
    }
}

=======
    public void run(String... args) throws Exception {
        dataFactory.seed(); // This will seed the data when the application starts.
    }
}
>>>>>>> 2b72c40 (week 5)
