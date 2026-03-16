package bsketservice.infra.exceptions;


import bsketservice.infra.exceptions.dto.DefaultExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(DataNotFoundException.class)
    public ResponseEntity<DefaultExceptionDto> handlerDataNotFoundException(DataNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new DefaultExceptionDto(ex.getMessage()));
    }


    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<DefaultExceptionDto> handlerBusinessException(BusinessException ex) {
        return ResponseEntity.status(ex.getStatusCode()).body(new DefaultExceptionDto(ex.getMessage()));
    }

    public ResponseEntity<DefaultExceptionDto> defaultException(Exception ex) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new DefaultExceptionDto(ex.getMessage()));
    }

}
