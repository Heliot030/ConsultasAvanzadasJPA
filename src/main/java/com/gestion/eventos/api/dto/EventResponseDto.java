package com.gestion.eventos.api.dto;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

@Data
public class EventResponseDto {
    private Long id;
    private String name;
    private LocalDate date;
    private String location;
    private Long category;
    private String categoryName;
    private Set<SpeakerResponseDto> speakerDto;
}
