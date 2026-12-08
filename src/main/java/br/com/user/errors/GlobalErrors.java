package br.com.user.errors;


import br.com.user.dto.ErrorMessage;
import br.com.user.dto.ValidatedFields;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalErrors {

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<ErrorMessage>userNotFound(UserNotFound ex){
        var errors = new ErrorMessage(HttpStatus.NOT_FOUND,ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?>ValidFields(MethodArgumentNotValidException exception){
        var error = exception.getFieldErrors();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error.stream().map(ValidatedFields::new).toList());
    }
}
