package com.ibm.sg.User.service;

import com.ibm.sg.User.model.Movie;
import com.ibm.sg.User.model.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    public List<Movie> getMovieDetails();

    public User getMovieDetailsAndRatingsByUserId(int userId);

    public List<User> getMovieDetailsAndRatings();
}
