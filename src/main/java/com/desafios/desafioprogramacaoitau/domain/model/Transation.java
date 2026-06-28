package com.desafios.desafioprogramacaoitau.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Transation {
    BigDecimal value;
    OffsetDateTime dateTime;

}
