package com.desafios.desafioprogramacaoitau.service;

import com.desafios.desafioprogramacaoitau.domain.dto.StatisticsResponseDTO;
import com.desafios.desafioprogramacaoitau.domain.dto.TransationRequestDTO;
import com.desafios.desafioprogramacaoitau.domain.model.Transation;
import com.desafios.desafioprogramacaoitau.exceptions.FutureTransactionException;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicationService {
    List<Transation> transationList = new ArrayList<>();

    public void createTransation(TransationRequestDTO requestDTO){

        if (requestDTO.dateTime().isAfter(OffsetDateTime.now())) {
            throw new FutureTransactionException("A transação NÃO DEVE acontecer no futuro");
        }

        transationList.add(new Transation(
                requestDTO.value(),
                requestDTO.dateTime()
        ));
    }

    public void deleteAllTransations(){
        transationList.clear();
    }

    public StatisticsResponseDTO getStatistics(){
        List<Transation> transctonsListFiltered = transationList.stream()
                .filter(t -> {
                    OffsetDateTime now = OffsetDateTime.now();
                    return t.getDateTime().isAfter(now.minusMinutes(1))
                            && t.getDateTime().isBefore(now);
                })
                .toList();

        int count = transctonsListFiltered.size();
        BigDecimal sum = transctonsListFiltered.stream().map(Transation::getValue).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);
        
        BigDecimal avg;
        if (count != 0){
            avg = sum.divide(BigDecimal.valueOf(count), RoundingMode.HALF_UP);
        } else avg = BigDecimal.ZERO;

        BigDecimal min = transctonsListFiltered.stream().map(Transation::getValue).min(BigDecimal::compareTo).orElse(BigDecimal.ZERO);
        BigDecimal max = transctonsListFiltered.stream().map(Transation::getValue).max(BigDecimal::compareTo).orElse(BigDecimal.ZERO);

        return new StatisticsResponseDTO(count, sum, avg, max, min);
    }


}
