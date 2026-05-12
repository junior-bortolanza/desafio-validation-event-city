package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.EventDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.entities.Event;
import com.devsuperior.bds04.repository.CityRepository;
import com.devsuperior.bds04.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EventService {
    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private CityRepository cityRepository;

    @Transactional(readOnly = true)
    public Page<EventDTO> findAllPaged(Pageable pageable) {
        Page<Event> event = eventRepository.findAll(pageable);
        return event.map(EventDTO::new);
    }

    @Transactional
    public EventDTO insert(EventDTO dto) {
        Event entity = new Event();
        CopyToEntity(dto, entity);

        return new EventDTO(eventRepository.save(entity));
    }


    private void  CopyToEntity(EventDTO dto, Event entity) {
       entity.setName(dto.getName());
       entity.setDate(dto.getDate());
       entity.setUrl(dto.getUrl());
       entity.setDate(dto.getDate());

        City city = cityRepository.getReferenceById(dto.getCityId());
        entity.setCity(city);
    }
}
