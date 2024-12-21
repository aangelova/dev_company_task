package be.kdg.programming3.mycompany.presentation.jsonexport.dto;

public class DeveloperDTO {
    private int id;
    private String name;
    private int foundedYear;
    private String country;
    private String imageName;

    // Constructor
    public DeveloperDTO(int id, String name, int foundedYear, String country, String imageName) {
        this.id = id;
        this.name = name;
        this.foundedYear = foundedYear;
        this.country = country;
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

    public int getFoundedYear() {
        return foundedYear;
    }

    public void setFoundedYear(int foundedYear) {
        this.foundedYear = foundedYear;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    @Override
    public String toString() {
        return "DeveloperDTO{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", foundedYear=" + foundedYear +
                ", country='" + country + '\'' +
                ", imageName='" + imageName + '\'' +
                '}';
    }
}
