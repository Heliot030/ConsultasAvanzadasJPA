package com.gestion.eventos.api.service;

import com.gestion.eventos.api.domain.Speaker;
import com.gestion.eventos.api.dto.SpeakerRequestDto;
import com.gestion.eventos.api.exception.ResourceNotFoundException;
import com.gestion.eventos.api.mapper.SpeakerMapper;
import com.gestion.eventos.api.repository.SpeakerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SpeakerServiceImpl implements SpeakerService {

    private final SpeakerRepository speakerRepository;
    private final SpeakerMapper speakerMapper;

    @Override
    public Speaker save(SpeakerRequestDto requestDto) {
        Speaker speaker = speakerMapper.toEntity(requestDto);
        return speakerRepository.save(speaker);
    }

    @Override
    public Speaker findById(Long id) {
       return speakerRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Speaker not found with id: " + id)
        );
    }

    @Override
    public List<Speaker> findAll() {
        return speakerRepository.findAll();
    }

    @Override
    public Speaker update(Long id, SpeakerRequestDto requestDto) {
        Speaker speaker = speakerRepository.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("Speaker not found with id: " + id)
        );
        speakerMapper.updateSpeakerFromDto(requestDto,speaker);
        return speakerRepository.save(speaker);
    }

    @Override
    public void deleteById(Long id) {
        if (!speakerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Speaker not found with id: " + id);
        }
        speakerRepository.deleteById(id);
    }
}
