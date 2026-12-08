package br.com.user.enums;


import lombok.Getter;

@Getter
public enum Sex {
    MALE("Male"),
    FEMALE("Female");

    private final String descricao;

    Sex(String descricao){
        this.descricao = descricao;
    }
}
