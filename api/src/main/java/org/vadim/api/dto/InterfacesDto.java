package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Map;

public record InterfacesDto(
        Map<String, Object> screen,
        @JsonProperty("account_linking") Map<String, Object> accountLinking,
        @JsonProperty("audio_player") Map<String, Object> audio_player
) {}
