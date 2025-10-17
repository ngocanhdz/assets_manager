package vn.ngocanh.assetmanagement.asset.service.goodvalid;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = GoodValidator.class)
@Target({ ElementType.TYPE }) // Adjusted to apply to the class level
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface GoodChecked {
    String message() default "Good validation failed";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
