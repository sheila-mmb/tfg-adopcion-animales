package com.mimo.backend.repository;

import com.mimo.backend.model.ImagenAnimal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ImagenAnimalRepository extends JpaRepository<ImagenAnimal, Long> {

    // Las imágenes de un animal, la portada (orden 1) primero
    List<ImagenAnimal> findByAnimalIdAnimalOrderByOrdenAsc(Long idAnimal);
}
