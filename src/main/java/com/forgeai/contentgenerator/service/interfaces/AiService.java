package com.forgeai.contentgenerator.service.interfaces;

public interface AiService {

    /**
     * Genera el contenido completo a partir de los datos del producto.
     * Devuelve un array con:
     * [0] = longDescription
     * [1] = shortDescription
     * [2] = socialPost
     * [3] = hashtags
     */
    String[] generateContent(String productName, String features, String tone);
}