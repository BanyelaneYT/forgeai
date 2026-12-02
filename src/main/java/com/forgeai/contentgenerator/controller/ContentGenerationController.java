package com.forgeai.contentgenerator.controller;

import com.forgeai.contentgenerator.dto.request.GenerateContentRequest;
import com.forgeai.contentgenerator.dto.response.ContentGenerationResponse;
import com.forgeai.contentgenerator.service.interfaces.ContentGenerationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/generations")
@CrossOrigin(origins = "*")
public class ContentGenerationController {

    private final ContentGenerationService contentGenerationService;

    public ContentGenerationController(ContentGenerationService contentGenerationService) {
        this.contentGenerationService = contentGenerationService;
    }

    // Por ahora recibimos el userId por header (después lo sacamos del JWT)
    @PostMapping
    public ResponseEntity<ContentGenerationResponse> generateContent(
            @RequestHeader("X-User-Id") Long userId,
            @Valid @RequestBody GenerateContentRequest request) {

        ContentGenerationResponse response = contentGenerationService.generateContent(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ContentGenerationResponse>> getUserGenerations(
            @RequestHeader("X-User-Id") Long userId) {

        List<ContentGenerationResponse> generations = contentGenerationService.getUserGenerations(userId);
        return ResponseEntity.ok(generations);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContentGenerationResponse> getGenerationById(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id) {

        ContentGenerationResponse response = contentGenerationService.getGenerationById(userId, id);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGeneration(
            @RequestHeader("X-User-Id") Long userId,
            @PathVariable Long id) {

        contentGenerationService.deleteGeneration(userId, id);
        return ResponseEntity.noContent().build();
    }
}