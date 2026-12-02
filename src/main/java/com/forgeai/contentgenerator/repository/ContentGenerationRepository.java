package com.forgeai.contentgenerator.repository;

import com.forgeai.contentgenerator.entity.ContentGeneration;
import com.forgeai.contentgenerator.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContentGenerationRepository extends JpaRepository<ContentGeneration, Long> {

    // Trae todas las generaciones de un usuario, ordenadas de más reciente a más antigua
    List<ContentGeneration> findByUserOrderByCreatedAtDesc(User user);

    // Versión usando solo el ID del usuario (más conveniente)
    List<ContentGeneration> findByUserIdOrderByCreatedAtDesc(Long userId);

    // Cuenta cuántas generaciones tiene un usuario (útil para límites del plan gratuito)
    long countByUserId(Long userId);
}