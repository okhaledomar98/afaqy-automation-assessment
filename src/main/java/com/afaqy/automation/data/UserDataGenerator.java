package com.afaqy.automation.data;

import com.github.javafaker.Faker;

import java.util.List;
import java.util.Locale;
import java.util.Random;

/**
 * Generates randomised SignupUser instances for data-driven test runs.
 * Each call to generate() returns a unique user — no hard-coded values.
 */
public class UserDataGenerator {

    private static final Faker  faker  = new Faker(new Locale("en-US"));
    private static final Random random = new Random();

    private static final List<String> TITLES   = List.of("Mr", "Mrs");
    private static final List<String> MONTHS   = List.of(
            "January","February","March","April","May","June",
            "July","August","September","October","November","December");
    private static final List<String> COUNTRIES = List.of(
            "United States", "Canada", "Australia", "India", "United Kingdom");

    private UserDataGenerator() {}

    public static SignupUser generate() {
        String firstName = faker.name().firstName();
        String lastName  = faker.name().lastName();
        String uniqueTag = String.valueOf(System.currentTimeMillis());

        return SignupUser.builder()
                .name(firstName + " " + lastName)
                .email(firstName.toLowerCase() + "." + lastName.toLowerCase() + uniqueTag + "@testmail.com")

                .title(TITLES.get(random.nextInt(TITLES.size())))
                .password("Test@" + faker.number().digits(6))
                .day(String.valueOf(random.nextInt(28) + 1))
                .month(MONTHS.get(random.nextInt(MONTHS.size())))
                .year(String.valueOf(1980 + random.nextInt(25)))

                .firstName(firstName)
                .lastName(lastName)
                .company(faker.company().name())
                .address1(faker.address().streetAddress())
                .address2(faker.address().secondaryAddress())
                .country(COUNTRIES.get(random.nextInt(COUNTRIES.size())))
                .state(faker.address().state())
                .city(faker.address().city())
                .zipcode(faker.address().zipCode().replaceAll("[^0-9]", "").substring(0, Math.min(5, faker.address().zipCode().replaceAll("[^0-9]", "").length())))
                .mobileNumber(faker.phoneNumber().subscriberNumber(10))

                .newsletter(true)
                .specialOffers(true)
                .build();
    }

    /** Convenience: generate N users at once for parameterised tests. */
    public static Object[][] generateMultiple(int count) {
        Object[][] data = new Object[count][1];
        for (int i = 0; i < count; i++) {
            data[i][0] = generate();
        }
        return data;
    }
}
