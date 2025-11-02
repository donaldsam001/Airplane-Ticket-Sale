package com.example.AirPlaneTicketSale.Mapper;
import com.example.AirPlaneTicketSale.DTO.Request.RoleRequest;
import com.example.AirPlaneTicketSale.DTO.Respone.RoleResponse;
import com.example.AirPlaneTicketSale.Entity.Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    @Mapping(target = "permissions", ignore = true)
    Role toRole(RoleRequest request);

    RoleResponse toRoleResponse(Role role);

}
