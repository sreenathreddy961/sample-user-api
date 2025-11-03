package com.ibm.sg.User.serviceImpl;

import com.ibm.sg.User.model.Movie;
import com.ibm.sg.User.model.User;
import com.ibm.sg.User.repository.UserRepository;
import com.ibm.sg.User.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    @Qualifier("movieWebClient")
    private WebClient movieWebClient;

    @Autowired
    @Qualifier("ratingWebClient")
    private WebClient ratingWebClient;

    @Override
    public List<Movie> getMovieDetails() {

        return movieWebClient.get()
                .uri("/movie")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Movie>>() {})
                .block();
    }

    @Override
    public List<User> getMovieDetailsAndRatings() {

        List<User> userList = userRepository.findAllUsers();

        List<User> movieList = userList.stream()
                .peek(user -> {
                            List<Movie> tempMovieList = movieWebClient.get()
                                    .uri("/movie/" + user.getId())
                                    .accept(MediaType.APPLICATION_JSON)
                                    .retrieve()
                                    .bodyToMono(new ParameterizedTypeReference<List<Movie>>() {
                                    })
                                    .block();
                            user.setMovieList(tempMovieList);
                        }
                ).toList();

        return movieList;
    }

    @Override
    public User getMovieDetailsAndRatingsByUserId(int userId) {

        User user = userRepository.findUserById(userId);
        List<Movie> movieList = movieWebClient.get()
                .uri("/movie/" + userId)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<List<Movie>>() {
                })
                .block();

        user.setMovieList(movieList);
        return user;
    }
}
