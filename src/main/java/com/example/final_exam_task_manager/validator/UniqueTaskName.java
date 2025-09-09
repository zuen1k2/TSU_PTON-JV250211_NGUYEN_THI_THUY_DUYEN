package com.example.final_exam_task_manager.validator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = CheckUniqueTaskName.class)
@Target({ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueTaskName {
    String message() default "Ten cong viec da ton tai !";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
