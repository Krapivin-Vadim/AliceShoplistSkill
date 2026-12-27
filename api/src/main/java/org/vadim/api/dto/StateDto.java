package org.vadim.api.dto;

public record StateDto(
        StateValue session,
        StateValue user,
        StateValue application
) {
}
