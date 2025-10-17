package vn.ngocanh.assetmanagement.asset.service.assetCategoryvalid;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = AssetCategoryValidator.class)
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface AssetCategoryChecked {
    String message() default "Invalid asset category";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
