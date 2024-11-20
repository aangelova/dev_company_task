package be.kdg.programming3.mycompany.presentation.configuration;

import be.kdg.programming3.mycompany.presentation.converters.StringToGameGenreConverter;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfiguration implements WebMvcConfigurer {
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new StringToGameGenreConverter());
    }
}

