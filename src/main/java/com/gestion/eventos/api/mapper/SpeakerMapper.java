package com.gestion.eventos.api.mapper;

import com.gestion.eventos.api.domain.Speaker;
import com.gestion.eventos.api.domain.User;
import com.gestion.eventos.api.dto.CategoryDto;
import com.gestion.eventos.api.dto.SpeakerDto;
import jdk.jfr.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface SpeakerMapper {
    SpeakerDto toDto(Speaker speaker);
    Speaker toEntity(Speaker speaker);
}
