package com.devsuperior.bds04.services;

import com.devsuperior.bds04.dto.CityDTO;
import com.devsuperior.bds04.entities.City;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CityService {


    @Transactional
    public CityDTO insert(CityDTO dto) {
        City city  = new City();
        city.setName(dto.getName());
        return new  CityDTO(city);
    }
}
