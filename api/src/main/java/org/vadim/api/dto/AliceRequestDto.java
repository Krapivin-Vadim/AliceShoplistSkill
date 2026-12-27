package org.vadim.api.dto;

public record AliceRequestDto(
        MetaDto meta,
        RequestDto request,
        SessionDto session,
        StateDto state,
        String version
) {
}
