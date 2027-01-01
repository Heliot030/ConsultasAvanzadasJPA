package com.gestion.eventos.api.dto;

import com.gestion.eventos.api.domain.User;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Data
public class EventRequestDto {
    @NotBlank(message = "El nombre del evento no puede estar vacío.")
    private String name;

    @NotNull(message = "La fecha no puede ser nula.")
    private LocalDate date;

    @NotBlank(message = "La ubicación no puede estar vacía.")
    private String location;

    @NotNull(message = "No deben ir vacio la categoria")
    private Long category;
    private Set<Long> speakersIds;

}
