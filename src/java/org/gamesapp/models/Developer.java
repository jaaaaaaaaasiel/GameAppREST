package org.gamesapp.models;

public class Developer {
    private int idDeveloper;
    private String name;
    private String country;
    private int foundationYear;

    public Developer() {}

    public Developer(int idDeveloper, String name, String country, int foundationYear) {
        this.idDeveloper = idDeveloper;
        this.name = name;
        this.country = country;
        this.foundationYear = foundationYear;
    }

    public int getIdDeveloper() { return idDeveloper; }
    public void setIdDeveloper(int idDeveloper) { this.idDeveloper = idDeveloper; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public int getFoundationYear() { return foundationYear; }
    public void setFoundationYear(int foundationYear) { this.foundationYear = foundationYear; }
}