package com.gestion.eventos.api.dto;

import lombok.Data;

import java.util.List;
@Data
public class UserResponseDto {
    private String id;
    private String name;
    private String username;
    private String email;

    private List<RoleDto> roles;
    private List<EventSummaryDto> attendedEvents;
}
