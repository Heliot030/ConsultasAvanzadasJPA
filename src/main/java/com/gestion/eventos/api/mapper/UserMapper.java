package com.gestion.eventos.api.mapper;

import com.gestion.eventos.api.domain.Role;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.exception.ResourceNotFoundException;
import com.gestion.eventos.api.security.dto.RegisterDto;
import com.gestion.eventos.api.repository.RoleRepository;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Collections;
import java.util.Set;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class UserMapper {

    @Autowired
    protected RoleRepository roleRepository;

    @Mapping(target = "password", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles",source = "registerDto.roles",
            qualifiedByName = "mapRolesStringToRoles")
    public abstract User registerDtoToUser(RegisterDto registerDto);

    @Named("mapRolesStringToRoles")
    public Set<Role> mapRolesStringToRoles(Set<String> rolesNames) {
        //Set<Role> roleSet = new HashSet<>();
        if (rolesNames == null || rolesNames.isEmpty()) {
            return  roleRepository.findByName("ROLE_USER")
                    .map(Collections :: singleton)
                    .orElseThrow(
                            () -> new ResourceNotFoundException("Errror ROLE_USER  no encontrado" +
                                    "asegurarse que exista ROLE_USER")
                    );
        }

        return rolesNames.stream()
                .map(
                        rolesName -> roleRepository.findByName(rolesName)
                                .orElseThrow(()->new ResourceNotFoundException("Error encontara el rol "
                                                + rolesName)))
                                .collect(Collectors.toSet());
    }











}
