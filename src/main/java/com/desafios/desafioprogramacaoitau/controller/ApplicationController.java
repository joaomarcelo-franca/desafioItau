package com.desafios.desafioprogramacaoitau.controller;

import com.desafios.desafioprogramacaoitau.domain.dto.StatisticsResponseDTO;
import com.desafios.desafioprogramacaoitau.domain.dto.TransationRequestDTO;
import com.desafios.desafioprogramacaoitau.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.resilience.annotation.ConcurrencyLimit;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService service;


    @PostMapping("transacao")
    public ResponseEntity<Void> createTransition(@RequestBody TransationRequestDTO requestDTO){
        service.createTransation(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @DeleteMapping("transacao")
    public ResponseEntity<Void> deleteTransition(){
        service.deleteAllTransations();
        return ResponseEntity.ok().build();
    }

    @GetMapping("estatistica")
    public ResponseEntity<StatisticsResponseDTO> getStatistics(){
        StatisticsResponseDTO statistics = service.getStatistics();
        return ResponseEntity.status(HttpStatus.OK).body(statistics);
    }

}
