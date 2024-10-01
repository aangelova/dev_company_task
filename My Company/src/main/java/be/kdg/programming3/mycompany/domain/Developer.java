package be.kdg.programming3.mycompany.domain;

public class Developer {
    private String name;
    private int foundedYear;
    private String country;

    public Developer(String name, int foundedYear, String country) {
        this.name = name;
        this.foundedYear = foundedYear;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public int getFoundedYear() {
        return foundedYear;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return String.format("Developer{name='%s', foundedYear=%d, country='%s'}", name, foundedYear, country);
    }
}

