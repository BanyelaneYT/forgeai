package com.forgeai.contentgenerator.service.impl;

import com.forgeai.contentgenerator.service.interfaces.AiService;
import org.springframework.stereotype.Service;

@Service
public class AiServiceImpl implements AiService {

    @Override
    public String[] generateContent(String productName, String features, String tone) {

        // Versión mock (simula respuesta de IA)
        // Más adelante reemplazamos esto por una llamada real a la API de IA

        String longDescription = String.format(
            "Descubre %s, un producto diseñado para destacar. %s. Ideal para quienes buscan calidad y resultados con un estilo %s.",
            productName, features, tone.toLowerCase()
        );

        String shortDescription = String.format(
            "%s - %s. Perfecto para un estilo %s.",
            productName, features, tone.toLowerCase()
        );

        String socialPost = String.format(
            "¡Nuevo! %s ya está aquí \n\n%s\n\nEstilo: %s\n¿Listo para probarlo? ",
            productName, features, tone
        );

        String hashtags = String.format(
            "#%s #ProductoNuevo #Emprendimiento #%s #Oferta",
            productName.replace(" ", ""), tone.replace(" ", "")
        );

        return new String[]{longDescription, shortDescription, socialPost, hashtags};
    }
}