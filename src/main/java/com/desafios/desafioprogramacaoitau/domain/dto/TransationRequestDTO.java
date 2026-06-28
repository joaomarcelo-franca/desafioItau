package com.desafios.desafioprogramacaoitau.domain.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

public record TransationRequestDTO(
        @PositiveOrZero @NotNull
        BigDecimal value,
        @NotNull
        OffsetDateTime dateTime
) {
}
