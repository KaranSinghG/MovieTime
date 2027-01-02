package com.movieTime.server.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record MovieRequest(@NotBlank String title, @NotNull Integer releaseYear, Boolean watched) {
}
