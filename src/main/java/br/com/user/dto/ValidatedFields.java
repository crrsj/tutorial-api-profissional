package br.com.user.dto;

import org.springframework.validation.FieldError;

public record ValidatedFields(String field, String message) {
    public  ValidatedFields(FieldError errors){
        this(errors.getField() ,errors.getDefaultMessage());
    }
}
