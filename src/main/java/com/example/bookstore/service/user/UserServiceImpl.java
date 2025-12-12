package com.example.bookstore.service.user;

import com.example.bookstore.dto.request.UserRequest;
import com.example.bookstore.dto.response.UserResponse;
import com.example.bookstore.exception.RuleException;
import com.example.bookstore.model.User;
import com.example.bookstore.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public UserResponse save (UserRequest userRequest) {
        Optional<User> byUsername =
                userRepository.findByUsername(userRequest.getUsername());
        if (byUsername.isPresent())
            throw new RuleException("Username.already.exists");
        return createUserResponse(userRepository.save(createUser(userRequest)));
    }
    private UserResponse createUserResponse(User user) {
        return UserResponse.builder()
                .id(user.getId())
                .username(user.getUsername())
                .build();
    }
    private User createUser(UserRequest userRequest) {
        return User.builder().username(userRequest.getUsername())
                .password(userRequest.getPassword()).build();

    }

}
