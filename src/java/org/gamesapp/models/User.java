package org.gamesapp.models;

public class User {
    private int idUser;
    private String username;
    private String email;
    private String password;
    private String registrationDate; 
    private int status; 

    public User() {}

    public User(int idUser, String username, String email, String password, String registrationDate, int status) {
        this.idUser = idUser;
        this.username = username;
        this.email = email;
        this.password = password;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(String registrationDate) { this.registrationDate = registrationDate; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
}