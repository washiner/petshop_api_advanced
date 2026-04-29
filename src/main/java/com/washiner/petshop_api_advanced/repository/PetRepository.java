package com.washiner.petshop_api_advanced.repository;

import com.washiner.petshop_api_advanced.domain.entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PetRepository extends JpaRepository<Pet, Long> {
}