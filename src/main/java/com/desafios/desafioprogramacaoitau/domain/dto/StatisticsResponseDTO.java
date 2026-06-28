package com.desafios.desafioprogramacaoitau.domain.dto;

import lombok.Getter;

import java.math.BigDecimal;
public record StatisticsResponseDTO(
        Integer count,
        BigDecimal sum,
        BigDecimal avg,
        BigDecimal min,
        BigDecimal max
) {
}
