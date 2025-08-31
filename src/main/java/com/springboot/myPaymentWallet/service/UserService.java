package com.springboot.myPaymentWallet.service;

import com.springboot.myPaymentWallet.dto.CreateUserRequest;
import com.springboot.myPaymentWallet.model.User;
import com.springboot.myPaymentWallet.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User createUser(CreateUserRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmailId(request.getEmailId());
        userRepository.save(user);
        return user;
    }

    public Optional<User> getUser(Integer id) {
        return userRepository.findById(id);
    }
}

