package com.forgeai.contentgenerator.service.interfaces;

import com.forgeai.contentgenerator.dto.request.GenerateContentRequest;
import com.forgeai.contentgenerator.dto.response.ContentGenerationResponse;

import java.util.List;

public interface ContentGenerationService {

    ContentGenerationResponse generateContent(Long userId, GenerateContentRequest request);

    List<ContentGenerationResponse> getUserGenerations(Long userId);

    ContentGenerationResponse getGenerationById(Long userId, Long generationId);

    void deleteGeneration(Long userId, Long generationId);
}