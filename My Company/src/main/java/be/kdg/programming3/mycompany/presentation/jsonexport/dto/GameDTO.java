package be.kdg.programming3.mycompany.presentation.jsonexport.dto;

import java.time.LocalDate;

public class GameDTO {
    private int id;
    private String name;
    private LocalDate releaseDate;
    private double price;
    private String genre;
    private String imageName;

    // Constructor
    public GameDTO(int id, String name, LocalDate releaseDate, double price, String genre, String imageName) {
        this.id = id;
        this.name = name;
        this.releaseDate = releaseDate;
        this.price = price;
        this.genre = genre;
        this.imageName = imageName;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    @Override
    public String toString() {
        return "GameDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", releaseDate=" + releaseDate +
                ", price=" + price +
                ", genre='" + genre + '\'' +
                ", imageName='" + imageName + '\'' +
                '}';
    }
}
