package com.desafios.desafioprogramacaoitau.controller;

import com.desafios.desafioprogramacaoitau.domain.dto.ErrorResponse;
import com.desafios.desafioprogramacaoitau.exceptions.FutureTransactionException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandlerController {

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> handleFutureTransactionExcelption(FutureTransactionException ex) {

        ErrorResponse response = new ErrorResponse(
                "FUTURE_TRANSACTION_ERROR",
                ex.getMessage()
        );

        return ResponseEntity
                .status(422)
                .body(response);
    }


}
