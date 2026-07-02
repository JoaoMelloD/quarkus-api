package org.mello.minha_api.infrastructure.digimonapi.dto;

import java.util.List;

public record DigimonApiListResponse(
        List<DigimonApiDigimonResult> content,
        DigimonApiPageable pageable
) {
}
