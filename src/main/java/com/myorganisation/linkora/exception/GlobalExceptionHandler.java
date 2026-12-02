package com.myorganisation.linkora.exception;

import com.myorganisation.linkora.dto.response.GenericResponseDto;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<GenericResponseDto> handleUserNotFoundException(UserNotFoundException ex) {
        GenericResponseDto genericResponseDto = new GenericResponseDto();
        genericResponseDto.setMessage(ex.getMessage());
        genericResponseDto.setSuccess(false);

        return new ResponseEntity<>(genericResponseDto, HttpStatusCode.valueOf(404));
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<GenericResponseDto> handleRuntimeException(RuntimeException ex) {
        GenericResponseDto genericResponseDto = new GenericResponseDto();
        genericResponseDto.setMessage(ex.getMessage());
        genericResponseDto.setSuccess(false);

        return new ResponseEntity<>(genericResponseDto, HttpStatusCode.valueOf(400));
    }
}
