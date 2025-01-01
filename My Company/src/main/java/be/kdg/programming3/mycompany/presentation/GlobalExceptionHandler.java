package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.exception.DuplicateGameNameException;
import org.springframework.dao.DataAccessException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(DataAccessException.class)
    public String handleDatabaseException(DataAccessException ex, Model model) {
        logger.error("Database error occurred: ", ex);
        model.addAttribute("errorMessage", "A database error occurred. Please try again later.");
        return "errors/database-error";
    }

    @ExceptionHandler(DuplicateGameNameException.class)
    public String handleDuplicateGameNameException(DuplicateGameNameException ex, Model model) {
        logger.warn("Handled DuplicateGameNameException: " + ex.getMessage());
        model.addAttribute("errorMessage", ex.getMessage());
        return "errors/generic-error";
    }


    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception ex, Model model) {
        logger.error("An unexpected error occurred: ", ex);
        model.addAttribute("errorMessage", "An unexpected error occurred. Please contact support.");
        return "errors/generic-error";
    }
}