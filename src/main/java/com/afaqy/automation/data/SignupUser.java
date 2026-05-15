package com.afaqy.automation.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * POJO representing all data required to complete the AutomationExercise sign-up form.
 * Built by UserDataGenerator — no hard-coded values anywhere in the framework.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignupUser {

    // ── Step 1: Signup entry (name + email) ──────────────────────
    private String name;
    private String email;

    // ── Step 2: Account information ──────────────────────────────
    private String title;       // "Mr" or "Mrs"
    private String password;
    private String day;
    private String month;
    private String year;

    // ── Step 3: Address information ──────────────────────────────
    private String firstName;
    private String lastName;
    private String company;
    private String address1;
    private String address2;
    private String country;
    private String state;
    private String city;
    private String zipcode;
    private String mobileNumber;

    // ── Optional preferences ─────────────────────────────────────
    private boolean newsletter;
    private boolean specialOffers;
}
