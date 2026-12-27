package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.UUID;

public record SessionDto(
        @JsonProperty("message_id") int messageId,
        @JsonProperty("session_id") UUID sessionId,
        @JsonProperty("user_id") String userId,
        UserDto user,
        ApplicationDto application,
        @JsonProperty("new") Boolean isNew
) {}
