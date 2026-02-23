package de.benjaminmaiwald.insurancepricing.common.exceptions;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Slf4j
@ControllerAdvice
public final class ExceptionResponseHandler extends ResponseEntityExceptionHandler {

  @ExceptionHandler(value = {NoSuchEntityException.class})
  public ResponseEntity<Object> handleNotFound(
      NoSuchEntityException exception, WebRequest request) {
    log.warn("Entity not found", exception);
    return super.handleExceptionInternal(
        exception, exception.getMessage(), new HttpHeaders(), HttpStatus.NOT_FOUND, request);
  }

  @ExceptionHandler(value = {ConstraintViolationException.class})
  public ResponseEntity<Object> handleValidationExceptions(
          jakarta.validation.ConstraintViolationException exception, WebRequest request) {
    log.warn("Validation failed", exception);
    return super.handleExceptionInternal(
            exception, exception.getMessage(), new HttpHeaders(), HttpStatus.BAD_REQUEST, request);
  }

  @ExceptionHandler(value = {Exception.class})
  public ResponseEntity<Object> handlerForUnexpectedExceptions(
      // Jede übrige Exception fangen und intern handeln, damit keine Stacktraces
      // und damit Informationen an eventuelle Angreifer ausgegeben werden
      Exception exception, WebRequest request) {
    log.error("Caught unhandled exception", exception);
    return super.handleExceptionInternal(
        exception, "Internal error", new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR, request);
  }
}
