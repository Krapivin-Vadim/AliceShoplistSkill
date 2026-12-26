package org.vadim.api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ApplicationDto (
        @JsonProperty("application_id") String applicationId
){}
