package com.example.flakyfilo.global.exception;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDataIntegrityViolation(DataIntegrityViolationException ex) {
        Throwable cause = ex;

        while(cause != null) {
            cause = cause.getCause();

            if(cause instanceof ConstraintViolationException cve) {
                if("product_name_key".equals(cve.getConstraintName()) && "23505".equals(cve.getSQLState())) {
                    return ResponseEntity.status(HttpStatus.CONFLICT).body("이미 존재하는 상품명입니다.");
                }

                if("uk_production_product_date".equals(cve.getConstraintName()) && "23505".equals(cve.getSQLState())) {
                    return ResponseEntity.status(HttpStatus.CONFLICT).body("동일 상품·동일 날짜의 생산 기록이 이미 존재합니다.");
                }

                if("uk_sale_product_date_channel".equals(cve.getConstraintName()) && "23505".equals(cve.getSQLState())) {
                    return ResponseEntity.status(HttpStatus.CONFLICT).body("동일 상품·동일 날짜·동일 채널의 판매 기록이 이미 존재합니다.");
                }
            }
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("데이터 처리 중 오류가 발생했습니다.");
    }
}
