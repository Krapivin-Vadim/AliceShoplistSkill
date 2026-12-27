package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record MetaDto(
        String locale,
        String timezone,
        @JsonProperty("client_id") String clientId,
        InterfacesDto interfaces
) {}
