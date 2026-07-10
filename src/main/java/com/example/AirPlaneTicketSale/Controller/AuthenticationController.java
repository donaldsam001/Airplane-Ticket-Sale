package com.example.AirPlaneTicketSale.Controller;

import java.text.ParseException;

import com.example.AirPlaneTicketSale.DTO.Request.AuthenticationRequest;
import com.example.AirPlaneTicketSale.DTO.Request.IntrospectRequest;
import com.example.AirPlaneTicketSale.DTO.Request.LogoutRequest;
import com.example.AirPlaneTicketSale.DTO.Request.RefreshRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.AuthenticationResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.IntrospectResponse;
import com.example.AirPlaneTicketSale.Service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;

    @PostMapping("/token")
    APIResponse<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) {
        var result = authenticationService.authenticate(request);
        return APIResponse.<AuthenticationResponse>builder().result(result).build();
    }

    @PostMapping("/introspect")
    APIResponse<IntrospectResponse> introspect(@RequestBody IntrospectRequest request)
            throws ParseException, JOSEException {
        var result = authenticationService.introspect(request);
        return APIResponse.<IntrospectResponse>builder().result(result).build();
    }

    @PostMapping("/logout")
    APIResponse<Void> logout(@RequestBody LogoutRequest request) throws ParseException, JOSEException {
        authenticationService.logout(request);
        return APIResponse.<Void>builder().build();
    }

    @PostMapping("/refresh")
    APIResponse<AuthenticationResponse> refresh(@RequestBody RefreshRequest request)
            throws ParseException, JOSEException {
        var result = authenticationService.refreshToken(request);
        return APIResponse.<AuthenticationResponse>builder().result(result).build();
    }
}
