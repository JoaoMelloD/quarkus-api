package org.mello.minha_api.infrastructure.digimonapi.dto;

public record DigimonApiPageable(
        int currentPage,
        int elementsOnPage,
        int totalElements,
        int totalPages,
        String previousPage,
        String nextPage
) {
}
