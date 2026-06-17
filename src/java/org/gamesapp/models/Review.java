package org.gamesapp.models;

public class Review {
    private int idReview;
    private int rating;
    private String comment;
    private String reviewDate; 
    private int idGame;
    private int idUser;

    public Review() {}

    public Review(int idReview, int rating, String comment, String reviewDate, int idGame, int idUser) {
        this.idReview = idReview;
        this.rating = rating;
        this.comment = comment;
        this.reviewDate = reviewDate;
        this.idGame = idGame;
        this.idUser = idUser;
    }

    public int getIdReview() { return idReview; }
    public void setIdReview(int idReview) { this.idReview = idReview; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String getReviewDate() { return reviewDate; }
    public void setReviewDate(String reviewDate) { this.reviewDate = reviewDate; }

    public int getIdGame() { return idGame; }
    public void setIdGame(int idGame) { this.idGame = idGame; }

    public int getIdUser() { return idUser; }
    public void setIdUser(int idUser) { this.idUser = idUser; }
}