package org.vadim.api.dto;

import java.util.List;

public record NluDto(
        List<String> tokens
) {}
