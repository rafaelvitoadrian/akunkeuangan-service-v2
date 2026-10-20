package com.vito.akunkeuangan.common.rest;
import com.vito.akunkeuangan.common.util.execption.AkunRestValidationException;
import com.vito.akunkeuangan.common.util.execption.AkunSecurityException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AkunSecurityExceptionHandler {
    private static final Logger LOG = LoggerFactory.getLogger(AkunSecurityExceptionHandler.class);

    @ExceptionHandler(AkunSecurityException.class)
    public ResponseEntity<?> handleRestValidationException(AkunSecurityException exception) {
        LOG.info(exception.getMessage());
        Map<String, String> error = new HashMap<>();
        error.put("response", exception.getMessage());

        return ResponseEntity
                .status(HttpStatus.NOT_ACCEPTABLE)
                .body(error);
    }
}
