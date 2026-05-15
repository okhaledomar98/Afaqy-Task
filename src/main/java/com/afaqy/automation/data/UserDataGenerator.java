package com.afaqy.automation.data;

import com.github.javafaker.Faker;

import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * Generates fully randomised SignupUser instances using Java Faker.
 *
 * Every call to generate() returns a unique user —
 * names, email, address, DOB, and phone are all random at runtime.
 *
 * Used as a TestNG @DataProvider to drive data-driven tests
 * without any hard-coded values in the test code.
 */
public class UserDataGenerator {

    private static final Faker  faker  = new Faker(new Locale("en-US"));
    private static final Random random = new Random();

    private static final List<String> TITLES    = List.of("Mr", "Mrs");
    private static final List<String> MONTHS    = List.of(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December");
    private static final List<String> COUNTRIES = List.of(
            "United States", "Canada", "Australia", "India");

    private UserDataGenerator() {}

    /** Generates one unique random user. */
    public static SignupUser generate() {
        String firstName  = faker.name().firstName();
        String lastName   = faker.name().lastName();
        String uniqueTag  = String.valueOf(System.currentTimeMillis());

        return SignupUser.builder()
                // Step 1
                .name(firstName + " " + lastName)
                .email(firstName.toLowerCase() + "." + lastName.toLowerCase()
                        + uniqueTag + "@testmail.com")
                // Step 2
                .title(TITLES.get(random.nextInt(TITLES.size())))
                .password("Test@" + faker.number().digits(6))
                .day(String.valueOf(random.nextInt(28) + 1))
                .month(MONTHS.get(random.nextInt(MONTHS.size())))
                .year(String.valueOf(1985 + random.nextInt(20)))
                // Step 3
                .firstName(firstName)
                .lastName(lastName)
                .company(faker.company().name())
                .address1(faker.address().streetAddress())
                .address2(faker.address().secondaryAddress())
                .country(COUNTRIES.get(random.nextInt(COUNTRIES.size())))
                .state(faker.address().state())
                .city(faker.address().city())
                .zipcode(faker.number().digits(5))
                .mobileNumber(faker.number().digits(10))
                // Preferences
                .newsletter(true)
                .specialOffers(true)
                .build();
    }

    /** Generates N users for a TestNG @DataProvider. */
    public static Object[][] generateMultiple(int count) {
        Object[][] data = new Object[count][1];
        for (int i = 0; i < count; i++) {
            data[i][0] = generate();
        }
        return data;
    }
}
