package com.test.livia.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.test.livia.entities.Owner;

@Repository
public interface OwnerRepository extends JpaRepository<Owner, Long> {
}
