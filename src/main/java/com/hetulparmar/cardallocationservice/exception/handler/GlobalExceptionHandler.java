package com.hetulparmar.cardallocationservice.exception.handler;

import com.hetulparmar.cardallocationservice.config.Translator;
import com.hetulparmar.cardallocationservice.model.enums.ErrorType;
import com.hetulparmar.cardallocationservice.model.response.ApiErrorResponse;
import com.hetulparmar.cardallocationservice.model.response.EntityResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;
import java.time.DateTimeException;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import com.hetulparmar.cardallocationservice.model.response.Error;

import static org.springframework.core.Ordered.HIGHEST_PRECEDENCE;

@Order(value = HIGHEST_PRECEDENCE)
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private final Translator translator;

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(@NonNull MethodArgumentNotValidException ex,
                                                                  @NonNull HttpHeaders headers,
                                                                  @NonNull HttpStatusCode status,
                                                                  @NonNull WebRequest request) {
        logger.info(ex);
        final Stream<Error.ErrorDetail> fieldErrorStream = getStreamOfErrorDetail(ex.getBindingResult().getFieldErrors(), ErrorType.INVALID_FIELD);
        final Stream<Error.ErrorDetail> globalErrorStream = getStreamOfErrorDetail(ex.getBindingResult().getGlobalErrors(), ErrorType.INVALID_DATA);
        return ResponseEntity.badRequest().body(getApiErrorResponse(Stream.concat(fieldErrorStream, globalErrorStream).toList(),request, HttpStatus.BAD_REQUEST));
    }

    private Stream<Error.ErrorDetail> getStreamOfErrorDetail(final List<? extends ObjectError> objectErrors,
                                                             final ErrorType errorType) {
        return objectErrors.stream().map(objectError -> {
            if (objectError instanceof FieldError fieldError) {
                return getFieldErrorDetail(fieldError, errorType);
            } else {
                return getObjectErrorDetail(objectError, errorType);
            }
        });
    }

    private Error.ErrorDetail getObjectErrorDetail(ObjectError objectError, ErrorType errorType) {
        return Error.ErrorDetail.builder().message(objectError.getDefaultMessage()).type(errorType).build();
    }

    private Error.ErrorDetail getFieldErrorDetail(FieldError fieldError, ErrorType errorType) {
        return Error.ErrorDetail.builder().field(fieldError.getField()).message(fieldError.getDefaultMessage()).type(errorType).build();
    }

    private ApiErrorResponse getApiErrorResponse(final List<Error.ErrorDetail> errorDetails, WebRequest webRequest, HttpStatusCode httpStatusCode) {

        String errorMessage = errorDetails.stream()
                .map(errorDetail -> errorDetail.getField() + " : " + errorDetail.getMessage())
                .collect(Collectors.joining(", "));
        return ApiErrorResponse.buildAPIErrorResponse(webRequest, httpStatusCode, -1, errorMessage, errorDetails);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(@NonNull HttpRequestMethodNotSupportedException ex,
                                                                         @Nullable HttpHeaders headers,
                                                                         @Nullable HttpStatusCode status,
                                                                         @Nullable WebRequest request) {
        logger.info(ex);
        var response = EntityResponse.builder().message(ex.getMessage()).code(HttpStatus.METHOD_NOT_ALLOWED.value()).build();
        return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED.value()).body(response);
    }

    @ExceptionHandler(value = SQLException.class)
    protected ResponseEntity<Object> handleSQLException(SQLException sqlException) {
        logger.fatal(sqlException);
        var response = EntityResponse.builder().message(sqlException.getMessage()).code(HttpStatus.METHOD_NOT_ALLOWED.value()).build();
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(value = NullPointerException.class)
    protected ResponseEntity<Object> handleNullPointerException(NullPointerException nullPointerException) {
        logger.fatal(nullPointerException);
        var response = EntityResponse.builder().message(nullPointerException.getMessage()).code(HttpStatus.NOT_FOUND.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = IOException.class)
    protected ResponseEntity<Object> handleIOException(IOException ioException) {
        logger.fatal(ioException);
        var response = EntityResponse.builder().message(ioException.getMessage()).code(HttpStatus.NO_CONTENT.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }

    @ExceptionHandler(value = IllegalArgumentException.class)
    protected ResponseEntity<Object> handleIllegalArgumentException(IllegalArgumentException illegalArgumentException) {
        logger.error(illegalArgumentException);
        var response = EntityResponse.builder().message(illegalArgumentException.getMessage()).code(HttpStatus.NOT_ACCEPTABLE.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(value = ArrayIndexOutOfBoundsException.class)
    protected ResponseEntity<Object> handleArrayIndexOutOfBoundsException(ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
        logger.error(arrayIndexOutOfBoundsException);
        var response = EntityResponse.builder().message(arrayIndexOutOfBoundsException.getMessage()).code(HttpStatus.NOT_ACCEPTABLE.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(value = StringIndexOutOfBoundsException.class)
    protected ResponseEntity<Object> handleStringIndexOutOfBoundsException(StringIndexOutOfBoundsException stringIndexOutOfBoundsException) {
        logger.error(stringIndexOutOfBoundsException);
        var response = EntityResponse.builder().message(stringIndexOutOfBoundsException.getMessage()).code(HttpStatus.NOT_ACCEPTABLE.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(value = FileNotFoundException.class)
    protected ResponseEntity<Object> handleFileNotFoundException(FileNotFoundException fileNotFoundException) {
        logger.fatal(fileNotFoundException);
        var response = EntityResponse.builder().message(fileNotFoundException.getMessage()).code(HttpStatus.NOT_FOUND.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = DateTimeException.class)
    protected ResponseEntity<Object> handleDateTimeException(DateTimeException dateTimeException) {
        logger.error(dateTimeException);
        var response = EntityResponse.builder().message(dateTimeException.getMessage()).code(HttpStatus.BAD_REQUEST.value()).build();
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(value = EnumConstantNotPresentException.class)
    protected ResponseEntity<Object> handleEnumConstantNotPresentException(EnumConstantNotPresentException enumConstantNotPresentException) {
        logger.error(enumConstantNotPresentException);
        var response = EntityResponse.builder().message(enumConstantNotPresentException.getMessage()).code(HttpStatus.NO_CONTENT.value()).build();
        return new ResponseEntity<>(response, HttpStatus.NO_CONTENT);
    }
}
