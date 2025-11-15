package com.example.AirPlaneTicketSale.Controller;

import com.example.AirPlaneTicketSale.DTO.Request.PermissionRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PermissionResponse;
import com.example.AirPlaneTicketSale.Service.PermissionService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/permissions")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionController {
    PermissionService permissionService;


    @PostMapping
    APIResponse<PermissionResponse> create(@RequestBody PermissionRequest request) {
        APIResponse<PermissionResponse> APIResponse = new APIResponse<>();
        APIResponse.setResult(permissionService.create(request));
        return APIResponse;
    }

    @GetMapping
    APIResponse<List<PermissionResponse>> getAll() {
        return APIResponse.<List<PermissionResponse>>builder()
                .result(permissionService.getAll())
                .build();
    }

    @DeleteMapping("/{permission}")
    APIResponse<Void> delete(@PathVariable String permission) {
        permissionService.delete(permission);
        return APIResponse.<Void>builder().build();
    }
}
