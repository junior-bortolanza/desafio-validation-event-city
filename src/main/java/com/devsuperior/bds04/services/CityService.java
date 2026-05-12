package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.entities.City;
import com.devsuperior.bds04.repository.CityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CityService {
    @Autowired
    private CityRepository cityRepository;

     public CityDTO insert(CityDTO dto) {
         City entity = new City();
         CopyToEntity(dto, entity);
         entity.setName(dto.getName());
         return new CityDTO(cityRepository.save(entity));
     }

     public List<CityDTO> findAllSortedByName() {
        List<City> cities = cityRepository.findAllByOrderByNameAsc();
        return cities
                .stream()
                .map(CityDTO::new)
                .collect(Collectors.toList());
     }

    private void  CopyToEntity(CityDTO cityDTO, City entity) {
        entity.setName(cityDTO.getName());
    }
}
