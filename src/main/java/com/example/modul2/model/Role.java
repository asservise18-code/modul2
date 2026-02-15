package com.example.modul2.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.example.modul2.exception.RoleException;
import lombok.Getter;
import lombok.AllArgsConstructor;

@Getter
@AllArgsConstructor
public enum Role {
    MANAGER("Менеджер"),
    ADMIN("Администратор");

    private final String displayName;

    @JsonValue
    public String toJson() {
        return displayName;
    }

    @JsonCreator
    public static Role fromString(String value) {
        return switch (value.toUpperCase()) {
            case "MANAGER" -> MANAGER;
            case "ADMIN" -> ADMIN;
            default -> throw new RoleException();
        };
    }
}
