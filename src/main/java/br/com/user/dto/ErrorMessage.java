package br.com.user.dto;

import org.springframework.http.HttpStatus;

public record ErrorMessage(HttpStatus status,String message) {
}
