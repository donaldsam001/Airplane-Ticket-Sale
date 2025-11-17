package com.example.AirPlaneTicketSale.Controller;

import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Repository.UserRepository;
import com.example.AirPlaneTicketSale.Repository.UserService;
import com.example.AirPlaneTicketSale.Service.UserServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import org.springframework.util.Assert;

import java.time.LocalDateTime;
import java.util.HashSet;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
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

    }

    @Test
    void createUser_valid() throws Exception{
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        String content = objectMapper.writeValueAsString(request);

        when(userService.register
                (any())).thenReturn(userResponse);

        // WHEN, THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/users")
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .content(content))
                .andExpect(MockMvcResultMatchers.status().isOk())
                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1000))
                .andExpect(MockMvcResultMatchers.jsonPath("result.id").value(5));
    }

    @Test
    void createUser_invalid() throws Exception{
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        request.setPasswordHash("123456789");
        String content = objectMapper.writeValueAsString(request);

        when(userService.register
                (any())).thenReturn(userResponse);

        // WHEN, THEN
        mockMvc.perform(MockMvcRequestBuilders.post("/users")
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .content(content))
                .andExpect(MockMvcResultMatchers.status().isBadRequest())
                .andExpect(MockMvcResultMatchers.jsonPath("code").value(1045))
                .andExpect(MockMvcResultMatchers.jsonPath("message").value("Password must be at least 8 characters, contain A-z, !@#..."));
    }


}
