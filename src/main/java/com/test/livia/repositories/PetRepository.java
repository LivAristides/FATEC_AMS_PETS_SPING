package com.test.livia.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.livia.entities.Pet;

@Repository
public interface PetRepository extends JpaRepository<Pet, Long> {
}
