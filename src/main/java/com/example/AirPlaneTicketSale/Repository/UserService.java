package com.example.AirPlaneTicketSale.Repository;

import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.User;

public interface UserService {
    UserResponse register(UserRegistrationRequest request);

    UserResponse findByEmail(String email);
}
