package com.afaqy.automation.data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignupUser {

    // Step 1 — name + email on the login/signup page
    private String name;
    private String email;

    // Step 2 — account information form
    private String title;        // "Mr" or "Mrs"
    private String password;
    private String day;
    private String month;
    private String year;

    // Step 3 — address information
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

    // Optional newsletter / offers (true by default)
    private boolean newsletter;
    private boolean specialOffers;
}
