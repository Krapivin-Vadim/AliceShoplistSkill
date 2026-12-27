package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RequestDto(
        RequestType type,
        String command,
        @JsonProperty("original_utterance") String originalUtterance
) {}
