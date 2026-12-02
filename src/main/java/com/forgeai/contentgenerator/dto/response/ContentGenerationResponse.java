package com.forgeai.contentgenerator.dto.response;

import java.time.LocalDateTime;

public class ContentGenerationResponse {

    private Long id;
    private String productName;
    private String features;
    private String tone;
    private String longDescription;
    private String shortDescription;
    private String socialPost;
    private String hashtags;
    private LocalDateTime createdAt;

    public ContentGenerationResponse(Long id, String productName, String features, String tone,
                                     String longDescription, String shortDescription,
                                     String socialPost, String hashtags, LocalDateTime createdAt) {
        this.id = id;
        this.productName = productName;
        this.features = features;
        this.tone = tone;
        this.longDescription = longDescription;
        this.shortDescription = shortDescription;
        this.socialPost = socialPost;
        this.hashtags = hashtags;
        this.createdAt = createdAt;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getProductName() {
        return productName;
    }

    public String getFeatures() {
        return features;
    }

    public String getTone() {
        return tone;
    }

    public String getLongDescription() {
        return longDescription;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getSocialPost() {
        return socialPost;
    }

    public String getHashtags() {
        return hashtags;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}