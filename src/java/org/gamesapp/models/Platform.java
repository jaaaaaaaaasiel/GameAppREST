package org.gamesapp.models;

public class Platform {
    private int idPlatform;
    private String name;
    private String company; 

    public Platform() {}

    public Platform(int idPlatform, String name, String company) {
        this.idPlatform = idPlatform;
        this.name = name;
        this.company = company;
    }

    public int getIdPlatform() { return idPlatform; }
    public void setIdPlatform(int idPlatform) { this.idPlatform = idPlatform; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
}