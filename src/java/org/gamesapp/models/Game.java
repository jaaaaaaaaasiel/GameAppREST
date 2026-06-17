package org.gamesapp.models;

public class Game {
    private int idGame;
    private String title;
    private String description;
    private String releaseDate; 
    private double price;
    private int idCategory;
    private int idDeveloper;
    private int status; 

    public Game() {}

    public Game(int idGame, String title, String description, String releaseDate, double price, int idCategory, int idDeveloper, int status) {
        this.idGame = idGame;
        this.title = title;
        this.description = description;
        this.releaseDate = releaseDate;
        this.price = price;
        this.idCategory = idCategory;
        this.idDeveloper = idDeveloper;
        this.status = status;
    }

    public int getIdGame() { return idGame; }
    public void setIdGame(int idGame) { this.idGame = idGame; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getReleaseDate() { return releaseDate; }
    public void setReleaseDate(String releaseDate) { this.releaseDate = releaseDate; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getIdCategory() { return idCategory; }
    public void setIdCategory(int idCategory) { this.idCategory = idCategory; }

    public int getIdDeveloper() { return idDeveloper; }
    public void setIdDeveloper(int idDeveloper) { this.idDeveloper = idDeveloper; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}