package com.example.AirPlaneTicketSale.Validator;

import java.util.Objects;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UserpasswordValidator implements ConstraintValidator<PasswordConstraint, String> {
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])" + // at least one digit
            "(?=.*[a-z])"
            + // at least one lowercase letter
            "(?=.*[A-Z])"
            + // at least one uppercase letter
            "(?=.*[@#$%^&+=!])"
            + // at least one special character
            "(?=\\S+$)"
            + // no whitespace
            ".{8,}$"; // at least 8 characters

    @Override
    public boolean isValid(String password, ConstraintValidatorContext constraintValidatorContext) {
        if (Objects.isNull(password)) return true;
        return password.matches(PASSWORD_PATTERN);
    }
}
