package com.test.livia.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.test.livia.dtos.OwnerResponse;
import com.test.livia.mappers.OwnerMapper;
import com.test.livia.repositories.OwnerRepository;

@Service
public class OwnerService {

    @Autowired
    private OwnerRepository ownerRepository;

    public List<OwnerResponse> getAllOwners() {
        return ownerRepository.findAll()
                .stream()
                .map(OwnerMapper::toDTO)
                .toList();
    }
}
