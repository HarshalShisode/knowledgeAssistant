package com.instapost.dailypost.service;

import com.instapost.dailypost.model.User;
import com.instapost.dailypost.respository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public void saveUser(User user) {
        userRepository.save(user);
    }

    public boolean validateUser(String username, String password) {
        Optional<User> user= userRepository.findByUsername(username);
        if(user.isPresent()){
            User validUser=user.get();
            return validUser.getPassword().equals(password);
        }
        return false;
    }
}
