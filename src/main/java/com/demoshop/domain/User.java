package com.demoshop.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class User {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String password;
    private final Gender gender;

    public enum Gender {
        MALE, FEMALE
    }
}
