package com.example.firstproject.service;

import com.example.firstproject.dto.CoffeeDto;
import com.example.firstproject.entity.Coffee;
import com.example.firstproject.repository.CoffeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CoffeeService {
    @Autowired
    private CoffeeRepository coffeeRepository;

    public Iterable<Coffee> index() {
        return coffeeRepository.findAll();
    }

    public Coffee show(Long id) {
        return coffeeRepository.findById(id).orElse(null);
    }

    public Coffee create(CoffeeDto coffeeDto) {
        Coffee coffeeEntity = coffeeDto.toEntity();
        if (coffeeEntity.getId() != null) return null;
        coffeeRepository.save(coffeeEntity);
        return coffeeEntity;
    }

    public Coffee update(Long id, CoffeeDto coffeeDto) {
        Coffee coffeeEntity = coffeeDto.toEntity();
        Coffee targetCoffee = coffeeRepository.findById(id).orElse(null);
        if(targetCoffee == null || coffeeEntity.getId() != id) return null;
        targetCoffee.patch(coffeeEntity);
        return coffeeRepository.save(coffeeEntity);
    }


    public Coffee delete(Long id) {
        Coffee targetCoffee = coffeeRepository.findById(id).orElse(null);
        if(targetCoffee == null) return null;
        coffeeRepository.delete(targetCoffee);
        return targetCoffee;
    }
}
