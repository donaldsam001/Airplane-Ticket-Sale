package com.example.AirPlaneTicketSale.Service;

import java.util.HashSet;
import java.util.List;

import com.example.AirPlaneTicketSale.DTO.Request.RoleRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.RoleResponse;
import com.example.AirPlaneTicketSale.Mapper.RoleMapper;
import com.example.AirPlaneTicketSale.Repository.PermissionRepository;
import com.example.AirPlaneTicketSale.Repository.RoleRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Service
@RequiredArgsConstructor
@Slf4j
public class RoleService {
    RoleRepository roleRepository;
    RoleMapper roleMapper;
    PermissionRepository permissionRepository;

    @PreAuthorize("hasRole('ADMIN')")
    public RoleResponse create(RoleRequest request) {
        var role = roleMapper.toRole(request);
        var permission = permissionRepository.findAllById(request.getPermissions());
        role.setPermissions(new HashSet<>(permission));
        role = roleRepository.save(role);

        return roleMapper.toRoleResponse(role);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    public List<RoleResponse> getAll() {
        var roles = roleRepository.findAll();

        return roles.stream().map(roleMapper::toRoleResponse).toList();
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void delete(String role) {
        roleRepository.deleteById(role);
    }
}
