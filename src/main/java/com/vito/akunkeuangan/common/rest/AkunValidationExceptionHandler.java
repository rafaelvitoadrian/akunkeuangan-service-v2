package com.vito.akunkeuangan.common.rest;
import com.vito.akunkeuangan.common.util.execption.AkunException;
import com.vito.akunkeuangan.common.util.execption.AkunRestValidationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class AkunValidationExceptionHandler {
    private static final Logger LOG = LoggerFactory.getLogger(AkunValidationExceptionHandler.class);

    @ExceptionHandler(AkunRestValidationException.class)
    public ResponseEntity<?> handleRestValidationException(AkunRestValidationException exception) {
        LOG.info(exception.getMessage());
        Map<String, String> error = new HashMap<>();
        error.put("response", exception.getMessage());

//        return ResponseEntity
//                .status(HttpStatus.UNAUTHORIZED)
//                .body(error);
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }
}
