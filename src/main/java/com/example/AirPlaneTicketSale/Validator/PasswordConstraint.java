package com.example.AirPlaneTicketSale.Validator;

import static java.lang.annotation.ElementType.PARAMETER;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Target({ElementType.FIELD, PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {UserpasswordValidator.class})
public @interface PasswordConstraint {
    String message() default "Password invalid.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
