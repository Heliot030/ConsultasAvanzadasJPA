package com.gestion.eventos.api.dto;

import com.gestion.eventos.api.repository.EventSummaryDto;

import java.time.LocalDate;
import java.util.List;

public class UserResponseDto {
    private String id;
    private String name;
    private String username;
    private String email;

    private List<RoleDto> roles;
    private List<EventSummaryDto> attendedEvents;
}
