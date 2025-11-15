package com.example.AirPlaneTicketSale.Service;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;

import com.example.AirPlaneTicketSale.Constant.PredefinedRole;
import com.example.AirPlaneTicketSale.DTO.Request.UpdateBookingRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UserRegistrationRequest;
import com.example.AirPlaneTicketSale.DTO.Request.UserUpdateRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.BookingResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.UserResponse;
import com.example.AirPlaneTicketSale.Entity.Booking;
import com.example.AirPlaneTicketSale.Entity.Passenger;
import com.example.AirPlaneTicketSale.Entity.Role;
import com.example.AirPlaneTicketSale.Entity.User;
import com.example.AirPlaneTicketSale.Exception.AppException;
import com.example.AirPlaneTicketSale.Exception.ErrorCode;
import com.example.AirPlaneTicketSale.Mapper.BookingMapper;
import com.example.AirPlaneTicketSale.Mapper.UserMapper;
import com.example.AirPlaneTicketSale.Repository.BookingRepository;
import com.example.AirPlaneTicketSale.Repository.RoleRepository;
import com.example.AirPlaneTicketSale.Repository.UserRepository;
import com.example.AirPlaneTicketSale.Repository.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PostAuthorize;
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
    BookingRepository bookingRepository;
    BookingMapper bookingMapper;
    RoleRepository roleRepository;

    @Override
    public UserResponse register(UserRegistrationRequest request) {
        log.info("Register");
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

        User user = userMapper.toUser(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPasswordHash()));
        user.setIsActive(true);
//        user.setRoles(Collections.singleton("CUSTOMER"));

        HashSet<Role> roles = new HashSet<>();
        roleRepository.findById(PredefinedRole.USER_ROLE).ifPresent(roles::add);

        user.setRoles(roles);

        user.setRegisteredAt(LocalDateTime.now());
        user.setIsActive(true);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    @PostAuthorize("hasRole('USER')")
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));
    }

    @PostAuthorize("returnObject.username == authentication.name")
    public UserResponse updateUser(String email, UserUpdateRequest request) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_EXISTED));

        userMapper.updateUser(user, request);

        return userMapper.toUserResponse(userRepository.save(user));

    }

    @PostAuthorize("returnObject.username == authentication.name")
    public BookingResponse updateBooking(String code, UpdateBookingRequest request) {
        Booking booking = bookingRepository.findByBookingCode(code)
                .orElseThrow(() -> new AppException(ErrorCode.BOOKING_NOT_FOUND));

        bookingMapper.updateBooking(booking, request);

        // ✅ ensure passengers know their booking
        if (booking.getPassengers() != null) {
            for (Passenger passenger : booking.getPassengers()) {
                passenger.setBooking(booking);
            }
        }

        booking.setStatus(request.getStatus());
        return bookingMapper.toBookingResponse(bookingRepository.save(booking));
    }

    


}