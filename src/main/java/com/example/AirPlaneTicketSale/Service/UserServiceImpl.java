package com.example.AirPlaneTicketSale.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Mapper.UserMapper;
import com.example.AirPlaneTicketSale.Repository.UserRepository;
import com.example.AirPlaneTicketSale.Repository.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {
    PasswordEncoder passwordEncoder = new BCryptPasswordEncoder(10);
    UserRepository userRepository;
    UserMapper userMapper;

    @Override
    public UserResponse register(UserRegistrationRequest request) {
        log.info("Register");
        //        if (userRepository.existsByEmail(request.getEmail())) {
        //            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        //        }

        User user = userMapper.toUser(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPasswordHash()));
        user.setIsActive(true);
        user.setRoles(Collections.singleton("CUSTOMER"));
        user.setRegisteredAt(LocalDateTime.now());
        user.setIsActive(true);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public User findByEmail(String email) {
        return null;
    }

//    public User getMyInfo(String email) {
//        User user =  userRepository.findByEmail(email);
//        return user;
//    }
}
