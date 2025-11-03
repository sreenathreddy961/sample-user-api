package com.ibm.sg.User.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Movie {

    @JsonIgnore
    public int movieId;
    @JsonIgnore
    public int userId;
    public String movieName;
    public String movieDesc;
    public double movieRating;
    public String movieFeedback;

    public Movie(int movieId, int userId, String movieName, String movieDesc, double movieRating, String movieFeedback) {
        this.movieId = movieId;
        this.userId = userId;
        this.movieName = movieName;
        this.movieDesc = movieDesc;
        this.movieRating = movieRating;
        this.movieFeedback = movieFeedback;
    }
}
