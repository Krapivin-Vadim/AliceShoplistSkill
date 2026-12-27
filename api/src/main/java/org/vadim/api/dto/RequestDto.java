package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RequestDto(
        RequestType type,
        String command,
        NluDto nlu,
        @JsonProperty("original_utterance") String originalUtterance
) {}
