package com.hama.user.service;

import com.hama.user.dto.UserSignupRequest;
import com.hama.user.repository.UserRepository;
import com.hama.user.entity.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    } // UserRepository를 자동으로 넣어주는 의존성 주입(DI)

    public User signUp(UserSignupRequest request) {
        User user = new User();

        user.setUserName(request.getUsername());
        user.setPassword(request.getPassword());
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setBirthDate(request.getBirthDate());
        user.setPhone(request.getPhone());

        return userRepository.save(user);
    }

    public User signup(UserSignupRequest request) {
    }
}
