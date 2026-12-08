package br.com.user.entity;


import br.com.user.enums.Sex;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "tb_user")
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;
    @Column(nullable = false)
    private LocalDateTime createdAt;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private Sex sex;
    @Column(nullable = false,unique = true)
    private String phone;
    @Column(nullable = false)
    private String email;

    @PrePersist
    public void date(){
        this.createdAt = LocalDateTime.now();
    }
}
