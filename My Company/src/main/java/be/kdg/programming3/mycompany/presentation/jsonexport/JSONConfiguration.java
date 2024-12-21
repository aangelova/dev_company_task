package be.kdg.programming3.mycompany.presentation.jsonexport;

import be.kdg.programming3.mycompany.presentation.jsonexport.convertors.JSONDateConvertor;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;

@Configuration
public class JSONConfiguration {
    @Bean
    public Gson gson() {
        GsonBuilder b = new GsonBuilder();
        b.registerTypeAdapter(LocalDate.class, new JSONDateConvertor().nullSafe());
        return b.setPrettyPrinting().create();
    }
}
