package com.forgeai.contentgenerator.service.impl;

import com.forgeai.contentgenerator.dto.request.GenerateContentRequest;
import com.forgeai.contentgenerator.dto.response.ContentGenerationResponse;
import com.forgeai.contentgenerator.entity.ContentGeneration;
import com.forgeai.contentgenerator.entity.User;
import com.forgeai.contentgenerator.repository.ContentGenerationRepository;
import com.forgeai.contentgenerator.repository.UserRepository;
import com.forgeai.contentgenerator.service.interfaces.AiService;
import com.forgeai.contentgenerator.service.interfaces.ContentGenerationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ContentGenerationServiceImpl implements ContentGenerationService {

    private final ContentGenerationRepository contentGenerationRepository;
    private final UserRepository userRepository;
    private final AiService aiService;

    public ContentGenerationServiceImpl(ContentGenerationRepository contentGenerationRepository,
                                        UserRepository userRepository,
                                        AiService aiService) {
        this.contentGenerationRepository = contentGenerationRepository;
        this.userRepository = userRepository;
        this.aiService = aiService;
    }

    @Override
    @Transactional
    public ContentGenerationResponse generateContent(Long userId, GenerateContentRequest request) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Llamamos a la IA
        String[] generated = aiService.generateContent(
                request.getProductName(),
                request.getFeatures(),
                request.getTone()
        );

        ContentGeneration generation = new ContentGeneration(
                user,
                request.getProductName(),
                request.getFeatures(),
                request.getTone()
        );

        generation.setLongDescription(generated[0]);
        generation.setShortDescription(generated[1]);
        generation.setSocialPost(generated[2]);
        generation.setHashtags(generated[3]);

        ContentGeneration saved = contentGenerationRepository.save(generation);

        return mapToResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContentGenerationResponse> getUserGenerations(Long userId) {
        return contentGenerationRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ContentGenerationResponse getGenerationById(Long userId, Long generationId) {
        ContentGeneration generation = contentGenerationRepository.findById(generationId)
                .orElseThrow(() -> new RuntimeException("Generación no encontrada"));

        if (!generation.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para ver esta generación");
        }

        return mapToResponse(generation);
    }

    @Override
    @Transactional
    public void deleteGeneration(Long userId, Long generationId) {
        ContentGeneration generation = contentGenerationRepository.findById(generationId)
                .orElseThrow(() -> new RuntimeException("Generación no encontrada"));

        if (!generation.getUser().getId().equals(userId)) {
            throw new RuntimeException("No tienes permiso para eliminar esta generación");
        }

        contentGenerationRepository.delete(generation);
    }

    // Método privado de mapeo (evita repetición de código)
    private ContentGenerationResponse mapToResponse(ContentGeneration generation) {
        return new ContentGenerationResponse(
                generation.getId(),
                generation.getProductName(),
                generation.getFeatures(),
                generation.getTone(),
                generation.getLongDescription(),
                generation.getShortDescription(),
                generation.getSocialPost(),
                generation.getHashtags(),
                generation.getCreatedAt()
        );
    }
}