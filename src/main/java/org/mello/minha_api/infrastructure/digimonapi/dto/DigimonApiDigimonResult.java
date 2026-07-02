package org.mello.minha_api.infrastructure.digimonapi.dto;

public record DigimonApiDigimonResult(
        int id,
        String name,
        String href,
        String image
) {
}
