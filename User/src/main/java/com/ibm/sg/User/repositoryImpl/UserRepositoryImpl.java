package com.ibm.sg.User.repositoryImpl;

import com.ibm.sg.User.model.User;
import com.ibm.sg.User.repository.UserRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Override
    public List<User> findAllUsers() {

        List<User> userList = new ArrayList<>();
        userList.add(new User(1, "Sreenath"));
        userList.add(new User(2, "Kavya"));
        userList.add(new User(3, "Sowmya"));
        userList.add(new User(4, "Laghima"));
        userList.add(new User(5, "Manish"));

        return userList;
    }

    @Override
    public User findUserById(int userId) {

        List<User> userList = new ArrayList<>();
        userList.add(new User(1, "Sreenath"));
        userList.add(new User(2, "Kavya"));
        userList.add(new User(3, "Sowmya"));
        userList.add(new User(4, "Laghima"));
        userList.add(new User(5, "Manish"));

        return userList.stream().filter(user -> user.getId() == userId).findFirst().orElse(null);
    }
}
