package com.praktikum.testing.otomation.utils;

import java.util.Random;
import java.util.UUID;

public class TestDataGenerator {

    private static final Random random = new Random();

    // =========================
    // USER DATA
    // =========================

    /**
     * Generate username unik
     */
    public static String generateUsername() {
        return "user_" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * Generate password valid
     */
    public static String generatePassword() {
        return "Pass@" + (1000 + random.nextInt(9000));
    }

    // =========================
    // PURCHASE / CHECKOUT DATA
    // =========================

    public static String generateName() {
        return "User Test";
    }

    public static String generateCountry() {
        return "Indonesia";
    }

    public static String generateCity() {
        return "Jakarta";
    }

    public static String generateCardNumber() {
        return "4111" + (10000000 + random.nextInt(90000000));
    }

    public static String generateMonth() {
        return String.valueOf(1 + random.nextInt(12));
    }

    public static String generateYear() {
        return String.valueOf(2025 + random.nextInt(5));
    }

    // =========================
    // INVALID / NEGATIVE DATA
    // =========================

    public static String emptyString() {
        return "";
    }

    public static String invalidPassword() {
        return "123";
    }
}
