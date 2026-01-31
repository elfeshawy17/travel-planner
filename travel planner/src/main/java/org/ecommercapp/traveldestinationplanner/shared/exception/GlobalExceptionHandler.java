package org.ecommercapp.traveldestinationplanner.shared.exception;

import jakarta.persistence.EntityExistsException;
import lombok.RequiredArgsConstructor;
import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.ecommercapp.traveldestinationplanner.shared.exception.custom.InvalidTokenException;
import org.ecommercapp.traveldestinationplanner.shared.util.ResponseFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final ResponseFactory responseFactory;

    @ExceptionHandler(InvalidTokenException.class)
    public ResponseEntity<ApiResponse<Object>> handleInvalidTokenException(InvalidTokenException e) {
        return responseFactory.error(HttpStatus.UNAUTHORIZED, e.getMessage());
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Object>> handleAuthException(AuthenticationException e) {
        return responseFactory.error(HttpStatus.UNAUTHORIZED, "Authentication failed: " + e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDenied(AccessDeniedException e) {
        return responseFactory.error(HttpStatus.FORBIDDEN, "You do not have permission to access this resource");
    }

    @ExceptionHandler(EntityExistsException.class)
    public ResponseEntity<ApiResponse<Object>> handleEntityExistsException(EntityExistsException e) {
        return responseFactory.error(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(Exception e) {
        return responseFactory.error(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
    }

}