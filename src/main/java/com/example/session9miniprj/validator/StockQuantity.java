package com.example.session9miniprj.validator;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = StockQuantityValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE})
public @interface StockQuantity {
    String message() default "không được vượt quá số lượng tồn kho hiện tại của thiết bị";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
