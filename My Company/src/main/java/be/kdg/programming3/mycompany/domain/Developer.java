package be.kdg.programming3.mycompany.domain;

public class Developer {
    private String name;
    private int foundedYear;
    private String country;
<<<<<<< HEAD

    public Developer(String name, int foundedYear, String country) {
        this.name = name;
        this.foundedYear = foundedYear;
        this.country = country;
    }

=======
    private String imageName;


    public Developer() {}

    public Developer(String name, int foundedYear, String country,  String imageName) {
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


>>>>>>> 2b72c40 (week 5)
    public String getName() {
        return name;
    }

<<<<<<< HEAD
=======
    public void setName(String name) {
        this.name = name;
    }

>>>>>>> 2b72c40 (week 5)
    public int getFoundedYear() {
        return foundedYear;
    }

<<<<<<< HEAD
=======
    public void setFoundedYear(int foundedYear) {
        this.foundedYear = foundedYear;
    }

>>>>>>> 2b72c40 (week 5)
    public String getCountry() {
        return country;
    }

<<<<<<< HEAD
    @Override
    public String toString() {
        return String.format("Developer{name='%s', foundedYear=%d, country='%s'}", name, foundedYear, country);
    }
}

=======
    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "Developer{" +
                "name='" + name + '\'' +
                ", foundedYear=" + foundedYear +
                ", country='" + country + '\'' +
                '}';
    }
}
>>>>>>> 2b72c40 (week 5)
