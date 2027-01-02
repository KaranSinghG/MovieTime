package com.movieTime.server.dto;

import jakarta.validation.constraints.NotBlank;

public record MovieRequest(@NotBlank String title, Integer releaseYear, Boolean watched) {
}
