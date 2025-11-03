package com.ibm.sg.User.controller;

import com.ibm.sg.User.model.Movie;
import com.ibm.sg.User.model.User;
import com.ibm.sg.User.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("")
    public List<User> movieDetailsAndRatings() {
        return userService.getMovieDetailsAndRatings();
    }

    @GetMapping("/{userId}")
    public User movieDetailsAndRatingsByUserId(@PathVariable int userId) {
        return userService.getMovieDetailsAndRatingsByUserId(userId);
    }

    @GetMapping("/movies")
    public List<Movie> movieDetails() {
        return userService.getMovieDetails();
    }

}
