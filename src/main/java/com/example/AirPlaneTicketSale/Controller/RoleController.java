package com.example.AirPlaneTicketSale.Controller;

import com.example.AirPlaneTicketSale.DTO.Request.RoleRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.APIResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.PermissionResponse;
import com.example.AirPlaneTicketSale.DTO.Respone.RoleResponse;
import com.example.AirPlaneTicketSale.Service.RoleService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/roles")
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class RoleController {
    RoleService roleService;

    @PostMapping
    APIResponse<RoleResponse> create(@RequestBody RoleRequest request){
        APIResponse<RoleResponse> APIResponse = new APIResponse<>();
        APIResponse.setResult(roleService.create(request));
        return APIResponse;
    }

    @GetMapping
    APIResponse<List<RoleResponse>> getAll() {
        return APIResponse.<List<RoleResponse>>builder()
                .result(roleService.getAll())
                .build();
    }

    @DeleteMapping("/{role}")
    APIResponse<Void> delete(@PathVariable String role) {
        roleService.delete(role);
        return APIResponse.<Void>builder().build();
    }
}
