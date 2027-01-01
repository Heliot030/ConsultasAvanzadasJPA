package com.gestion.eventos.api.service;

import com.gestion.eventos.api.domain.Category;
import com.gestion.eventos.api.domain.Event;
import com.gestion.eventos.api.domain.Speaker;
import com.gestion.eventos.api.dto.EventRequestDto;
import com.gestion.eventos.api.exception.ResourceNotFoundException;
import com.gestion.eventos.api.mapper.EventMapper;
import com.gestion.eventos.api.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EventService implements IEventService{

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final CategoryService categoryService;
    private final SpeakerService speakerService;


    @Override
    public List<Event> findAll() {
        return eventRepository.findAll();
    }

    @Override
    public Event save(EventRequestDto requestDto) {
        Event event = eventMapper.toEntity(requestDto);

        Category category = categoryService.findById(requestDto.getCategory());
        event.setCategory(category);

        if(requestDto.getSpeakersIds() != null && !requestDto.getSpeakersIds().isEmpty()) {
            Set<Speaker> speakers = requestDto.getSpeakersIds().stream()
                    .map(speakerService::findById)
                    .collect(Collectors.toSet());
            speakers.forEach(event::addSpeaker);
        }
        return eventRepository.save(event);
    }

    @Override
    public Event findById(Long id) {
        return eventRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Evento no encontrado con id: " + id)
        );
    }

    @Override
    public Event update(Long id, EventRequestDto requestDto) {
        Event event = eventRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Evento no encontrado con id: " + id)
        );
        eventMapper.updateEventFromDto(requestDto, event);

        if (!event.getCategory().getId().equals(requestDto.getCategory())){
            Category category = categoryService.findById(requestDto.getCategory());
            event.setCategory(category);
        }

        Set<Speaker> updatedSpeakers;
        if(requestDto.getSpeakersIds() !=null && !requestDto.getSpeakersIds().isEmpty()){
            updatedSpeakers = requestDto.getSpeakersIds().stream()
                    .map(speakerService::findById)
                    .collect(Collectors.toSet());
        } else {
            updatedSpeakers = new HashSet<>();
        }

        //Punto de partida existingEvent tiene [Luis] updatedSpeakers[Luis, Fernando]
        new HashSet<>(event.getSpeakers())
                .forEach(currentSpeaker -> {
                    if(!updatedSpeakers.contains(currentSpeaker)){
                        event.removeSpeaker(currentSpeaker);
                    }
                });

        updatedSpeakers.forEach(newSpeaker -> {
            if(!event.getSpeakers().contains(newSpeaker)){
                event.addSpeaker(newSpeaker);
            }
        });


        return eventRepository.save(event);
    }

    @Override
    public void deleteById(Long id) {
        Event eventToDelete = this.findById(id);
        eventRepository.delete(eventToDelete);
    }


}
