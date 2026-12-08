package br.com.user.dto;

import br.com.user.enums.Sex;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;


@Data
public class UserDto {
    private UUID id;
    private LocalDateTime createdAt;
    @NotBlank(message = "invalid name!")
    private String name;
    @NotNull(message = "not null!")
    private Sex sex;
    @NotBlank(message = "invalid phone!")
    private String phone;
    @Email(message = "invalid email!")
    @NotBlank(message = "please insert email!")
    private String email;

}
