package com.ibm.sg.User.repository;

import com.ibm.sg.User.model.User;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository {
    public User findUserById(int userId);

    public List<User> findAllUsers();
}
