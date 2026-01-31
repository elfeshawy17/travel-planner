package org.ecommercapp.traveldestinationplanner.shared.util;

import org.ecommercapp.traveldestinationplanner.shared.dto.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

@Component
public class ResponseFactory {

    public <T> ResponseEntity<ApiResponse<T>> ok(T data, String message) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.ok(data, message));
    }

    public <T> ResponseEntity<ApiResponse<T>> ok(T data) {
        return ok(data, "Operation successful");
    }

    public <T> ResponseEntity<ApiResponse<T>> created(T data) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.created(data, "Resource created successfully"));
    }

    public <T> ResponseEntity<ApiResponse<T>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status)
                .body(ApiResponse.error(status.value(), message));
    }

    public ResponseEntity<Void> noContent() {
        return ResponseEntity.noContent().build();
    }

}