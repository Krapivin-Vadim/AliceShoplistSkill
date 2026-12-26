package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record UserDto(
        @JsonProperty("user_id") String userId,
        @JsonProperty("access_token") String accessToken
) {}
