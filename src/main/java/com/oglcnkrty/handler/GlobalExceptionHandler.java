package com.oglcnkrty.handler;

import com.oglcnkrty.exception.BaseException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = BaseException.class)
    public ResponseEntity<ApiError> handleException(BaseException exception, WebRequest webRequest) {
        return ResponseEntity.badRequest().body(createApiError(exception.getMessage(), webRequest));
    }

    public <E> ApiError<E> createApiError(E message, WebRequest webRequest) {
        ApiError<E> apiError = new ApiError<>();
        Exception<E> exception = new Exception<>();

        exception.setCreateTime(new Date());
        exception.setHostName(getHostName());
        exception.setPath(webRequest.getDescription(false).substring(4));
        exception.setMessage(message);

        apiError.setStatusCode(HttpStatus.BAD_REQUEST.value());
        apiError.setException(exception);
        return apiError;
    }

    private String getHostName() {
        try {
            return InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            System.out.println(e.getMessage());
        }
        return null;
    }
}
