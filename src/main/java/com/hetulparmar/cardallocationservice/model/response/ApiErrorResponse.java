package com.hetulparmar.cardallocationservice.model.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.experimental.SuperBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.List;

@SuperBuilder(toBuilder = true)
@Getter
@EqualsAndHashCode(callSuper = false)
public class ApiErrorResponse extends Error {
    private Integer statusCode;
    private String path;
    private String method;
    @Builder.Default
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "DD-MM-YYY")
    private LocalDateTime timestamp = LocalDateTime.now();

    public static ApiErrorResponse setApiErrorResponse(int code, HttpStatus status, String message, String path, String httpMethod) {

        ApiErrorResponseBuilder<?, ?> responseBuilder = ApiErrorResponse.builder()
                .code(code)
                .statusCode(status.value())
                .message(message);

        responseBuilder.path(path);
        responseBuilder.method(httpMethod);

        return responseBuilder.build();
    }

    public static ApiErrorResponse setApiErrorResponse(int code, HttpStatusCode httpStatusCode, String message, WebRequest webRequest) {

        ApiErrorResponseBuilder<?, ?> responseBuilder = ApiErrorResponse.builder()
                .code(code)
                .statusCode(httpStatusCode.value())
                .message(message);

        if (webRequest instanceof ServletWebRequest servletWebRequest) {
            responseBuilder.path(servletWebRequest.getRequest().getServletPath());
            responseBuilder.method(servletWebRequest.getRequest().getMethod());
        }

        return responseBuilder.build();
    }

    public static ApiErrorResponse buildAPIErrorResponse(final WebRequest request,
                                                         final HttpStatusCode httpStatusCode,
                                                         final int errorCode,
                                                         final String errorMessage,
                                                         final List<ErrorDetail> errorDetails) {

        final ApiErrorResponseBuilder<?, ?> errorResponseBuilder = ApiErrorResponse.builder()
                .statusCode(httpStatusCode.value())
                .code(errorCode)
                .message(errorMessage)
                .errorDetails(errorDetails);
        if (request instanceof ServletWebRequest servletWebRequest) {
            errorResponseBuilder.path(servletWebRequest.getRequest().getServletPath());
            errorResponseBuilder.method(servletWebRequest.getRequest().getMethod());
        }
        return errorResponseBuilder.build();
    }
}
