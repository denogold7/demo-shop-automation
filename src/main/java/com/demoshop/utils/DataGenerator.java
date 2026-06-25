package com.demoshop.utils;

import com.demoshop.domain.User;
import com.github.javafaker.Faker;

import java.util.Locale;

public class DataGenerator {

    private static final Faker faker = new Faker(new Locale("en-US"));

    private DataGenerator() {
    }

    public static User generateRandomUser() {
        return User.builder()
                .firstName(faker.name().firstName())
                .lastName(faker.name().lastName())
                .email(faker.internet().emailAddress())
                .password("Test@123!Pass")
                .gender(faker.random().nextBoolean() ? User.Gender.MALE : User.Gender.FEMALE)
                .build();
    }

    public static String randomEmail() {
        return faker.internet().emailAddress();
    }

    public static String randomFirstName() {
        return faker.name().firstName();
    }

    public static String randomLastName() {
        return faker.name().lastName();
    }

    public static String randomPassword() {
        return "Auto@" + faker.number().digits(6) + "!";
    }

    public static String randomCity() {
        return faker.address().city();
    }

    public static String randomAddress() {
        return faker.address().streetAddress();
    }

    public static String randomZipCode() {
        return faker.address().zipCode().substring(0, 5);
    }

    public static String randomPhone() {
        return faker.phoneNumber().phoneNumber().replaceAll("[^0-9]", "").substring(0, 10);
    }

    public static String randomCompany() {
        return faker.company().name();
    }

    public static String randomProductName() {
        return faker.commerce().productName();
    }
}
