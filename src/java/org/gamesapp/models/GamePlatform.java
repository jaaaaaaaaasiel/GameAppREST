package org.gamesapp.models;

public class GamePlatform {
    private int idGamePlatform;
    private int idGame;
    private int idPlatform;

    public GamePlatform() {}

    public GamePlatform(int idGamePlatform, int idGame, int idPlatform) {
        this.idGamePlatform = idGamePlatform;
        this.idGame = idGame;
        this.idPlatform = idPlatform;
    }

    public int getIdGamePlatform() { return idGamePlatform; }
    public void setIdGamePlatform(int idGamePlatform) { this.idGamePlatform = idGamePlatform; }

    public int getIdGame() { return idGame; }
    public void setIdGame(int idGame) { this.idGame = idGame; }

    public int getIdPlatform() { return idPlatform; }
    public void setIdPlatform(int idPlatform) { this.idPlatform = idPlatform; }
}
