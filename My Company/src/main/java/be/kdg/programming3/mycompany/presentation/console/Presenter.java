package be.kdg.programming3.mycompany.presentation.console;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("console")
@Component
public class Presenter {
    private final View view;

    public Presenter(View view) {
        this.view = view;
    }

    public void run() {
        view.start();
    }
}
