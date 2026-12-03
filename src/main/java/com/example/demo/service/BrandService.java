package com.example.demo.service;

import com.example.demo.Entity.Brand;
import com.example.demo.repository.BrandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor

public class BrandService {

    private final BrandRepository brandRepository;

//    find all
    public List<Brand> findAll(){

        return brandRepository.findAll();

    }

//    find id
    public Brand findById(Long id){

        return brandRepository.findById(id).orElse(null);

    }

//    save
    public Brand save(Brand brand){

        brandRepository.findByNameIgnoreCase(brand.getName()).ifPresent(existing ->{

            boolean isDifferentRecord=brand.getId()==null|| !existing.getId().equals(brand.getId());

            if(isDifferentRecord){

                throw new IllegalArgumentException("ten brand da ton tai");

            }

        });

        return brandRepository.save(brand);

    }

//    delete
    public void deleteById(Long id){

        brandRepository.deleteById(id);

    }
}
