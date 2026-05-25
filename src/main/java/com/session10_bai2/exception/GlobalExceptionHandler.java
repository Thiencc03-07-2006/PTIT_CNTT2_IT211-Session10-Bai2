package com.session10_bai2.exception;
import com.session10_bai2.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors().stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst()
                .orElse("Du lieu khong hop le");

        log.warn("Du lieu dau vao khong hop le: {}", message);

        return new ResponseEntity<>(
                new ErrorResponse(400, "VALIDATION_ERROR", message),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntime(
            RuntimeException ex) {
        if (ex.getMessage() != null && (ex.getMessage().contains("Dut ket noi DB") || ex.getMessage().contains("Đứt kết nối DB"))) {
            return new ResponseEntity<>(
                    new ErrorResponse(500, "INTERNAL_ERROR", "He thong gap su co. Vui long thu lai."),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity<>(
                new ErrorResponse(400, "BAD_REQUEST", ex.getMessage()),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneral(Exception ex) {
        log.error("Loi he thong: {}", ex.getMessage(), ex);
        return new ResponseEntity<>(
                new ErrorResponse(500, "INTERNAL_ERROR",
                        "He thong gap su co. Vui long thu lai."),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
