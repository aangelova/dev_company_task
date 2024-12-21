package be.kdg.programming3.mycompany.presentation;

import be.kdg.programming3.mycompany.presentation.jsonexport.dto.DeveloperDTO;
import be.kdg.programming3.mycompany.presentation.jsonexport.dto.GameDTO;
import be.kdg.programming3.mycompany.service.DeveloperService;
import be.kdg.programming3.mycompany.service.GameService;
import com.google.gson.Gson;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpHeaders;


import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/export")
public class JSONExportController {

    private final DeveloperService developerService;
    private final GameService gameService;
    private final Gson gson;

    @Autowired
    public JSONExportController(DeveloperService developerService, GameService gameService, Gson gson) {
        this.developerService = developerService;
        this.gameService = gameService;
        this.gson = gson;
    }


    @GetMapping("/developers")
    public ResponseEntity<String> exportDevelopers() {
        // Fetch all developers and map to DTOs
        List<DeveloperDTO> developerDTOs = developerService.getAllDevelopers().stream()
                .map(developer -> new DeveloperDTO(
                        developer.getId(),
                        developer.getName(),
                        developer.getFoundedYear(),
                        developer.getCountry(),
                        developer.getImageName()))
                .collect(Collectors.toList());

        // Convert to JSON
        String jsonOutput = gson.toJson(developerDTOs);

        // Set headers for file download
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=developers.json");

        // Return JSON as downloadable file
        return ResponseEntity.ok()
                .headers(headers)
                .body(jsonOutput);
    }

    @GetMapping("/games")
    public ResponseEntity<String> exportGames() {
        // Fetch all games and map to DTOs
        List<GameDTO> gameDTOs = gameService.getAllGames().stream()
                .map(game -> new GameDTO(
                        game.getId(),
                        game.getName(),
                        game.getReleaseDate(),
                        game.getPrice(),
                        game.getGenre().name(), // Convert enum to string
                        game.getImageName()))
                .collect(Collectors.toList());

        // Convert to JSON
        String jsonOutput = gson.toJson(gameDTOs);

        // Set headers for file download
        HttpHeaders headers = new HttpHeaders();
        headers.add(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=games.json");

        // Return JSON as downloadable file
        return ResponseEntity.ok()
                .headers(headers)
                .body(jsonOutput);
    }
}
