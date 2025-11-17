package com.example.AirPlaneTicketSale.Service;

import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Repository.UserRepository;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDateTime;
import java.util.HashSet;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureMockMvc
public class UserServiceTest {
    @MockBean
    private UserRepository userRepository;
    private User user;

    @Autowired
    private UserServiceImpl userService;

    private UserRegistrationRequest request;
    private UserResponse userResponse;


    @BeforeEach
    void initData() {
        request = UserRegistrationRequest.builder()
                .email("alice004@example.com")
                .firstName("Donald")
                .lastName("Sam")
                .passwordHash("Sam1234567@")
                .phone("0123456789")
                .build();

        userResponse = UserResponse.builder()
                .id(5L)
                .email("alice004@example.com")
                .firstName("Donald")
                .lastName("Sam")
                .phone("0123456789")
                .isActive(true)
                .registeredAt(LocalDateTime.now())
                .roles(new HashSet<>())   // tránh null
                .build();

        user = User.builder()
                .id(5L)
                .email("alice004@example.com")
                .firstName("Donald")
                .lastName("Sam")
                .phone("0123456789")
                .username("alice004")
                .isActive(true)
                .build();
    }


    @Test
    void createUser_validRequest(){
        //GIVEN
        when(userRepository.existsByEmail(anyString())).thenReturn(false);
        when(userRepository.save(any())).thenReturn(user);

        //WHEN
        var response = userService.register(request);

        //THEN
//        Assertions.assertThat(response.getId()).isEqualTo(5);
        Assertions.assertThat(response.getEmail()).isEqualTo("alice004@example.com");
    }
}
