package com.forgeai.contentgenerator.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "content_generations")
public class ContentGeneration {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación con el usuario que generó el contenido
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false, length = 200)
    private String productName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String features;

    @Column(nullable = false, length = 50)
    private String tone; // Profesional, Amigable, Urgente, Elegante, etc.

    @Column(columnDefinition = "TEXT")
    private String longDescription;

    @Column(columnDefinition = "TEXT")
    private String shortDescription;

    @Column(columnDefinition = "TEXT")
    private String socialPost;

    @Column(columnDefinition = "TEXT")
    private String hashtags;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    // Constructor vacío (requerido por JPA)
    protected ContentGeneration() {
    }

    // Constructor de negocio
    public ContentGeneration(User user, String productName, String features, String tone) {
        this.user = user;
        this.productName = productName;
        this.features = features;
        this.tone = tone;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // Getters
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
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

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    // Setters (solo los necesarios)
    public void setLongDescription(String longDescription) {
        this.longDescription = longDescription;
        this.updatedAt = LocalDateTime.now();
    }

    public void setShortDescription(String shortDescription) {
        this.shortDescription = shortDescription;
        this.updatedAt = LocalDateTime.now();
    }

    public void setSocialPost(String socialPost) {
        this.socialPost = socialPost;
        this.updatedAt = LocalDateTime.now();
    }

    public void setHashtags(String hashtags) {
        this.hashtags = hashtags;
        this.updatedAt = LocalDateTime.now();
    }

    public void setProductName(String productName) {
        this.productName = productName;
        this.updatedAt = LocalDateTime.now();
    }

    public void setFeatures(String features) {
        this.features = features;
        this.updatedAt = LocalDateTime.now();
    }

    public void setTone(String tone) {
        this.tone = tone;
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ContentGeneration that = (ContentGeneration) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "ContentGeneration{" +
                "id=" + id +
                ", productName='" + productName + '\'' +
                ", tone='" + tone + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}