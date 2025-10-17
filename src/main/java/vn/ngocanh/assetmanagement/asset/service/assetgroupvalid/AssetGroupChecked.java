package vn.ngocanh.assetmanagement.asset.service.assetgroupvalid;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Constraint(validatedBy = AssetGroupValidator.class)
@Target({ ElementType.TYPE }) // Adjusted to apply to the class level
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AssetGroupChecked {
    String message() default "AssetGroup validation failed";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
