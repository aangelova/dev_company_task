package be.kdg.programming3.mycompany.presentation.converters;

import be.kdg.programming3.mycompany.domain.GameGenre;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToGameGenreConverter implements Converter<String, GameGenre> {
    @Override
    public GameGenre convert(String source) {
        try {
            return GameGenre.valueOf(source.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null; // handle invalid input case
        }
    }
}