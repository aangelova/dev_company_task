package be.kdg.programming3.mycompany.domain;

public class Developer {

    private static int idCounter = 1;

    private  int id;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private String name;
    private int foundedYear;
    private String country;
    private String imageName;


    public Developer() {}

    public Developer(String name, int foundedYear, String country,  String imageName) {
        this.id=idCounter++;
        this.name = name;
        this.foundedYear = foundedYear;
        this.country = country;
        this.imageName = imageName;
    }



    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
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

    @Override
    public String toString() {
        return "Developer{" +
                "id=" + id +
                "name='" + name + '\'' +
                ", foundedYear=" + foundedYear +
                ", country='" + country + '\'' +
                '}';
    }
}
