package be.kdg.programming3.mycompany.exception;

public class DuplicateGameNameException extends RuntimeException {
    public DuplicateGameNameException(String gameName) {
        super("A game with the name '" + gameName + "' already exists.");
    }
}