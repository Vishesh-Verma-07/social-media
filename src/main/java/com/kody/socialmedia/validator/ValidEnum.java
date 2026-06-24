package com.kody.socialmedia.validator;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import org.springframework.validation.annotation.Validated;

import jakarta.validation.Payload;

@Retention(RetentionPolicy.RUNTIME)
@Validated(value = ValidateEnum.class)
@Target(ElementType.FIELD)
public @interface ValidEnum {
	
	String message() default "Invalid enum value";
	
	Class<?>[] groups() default {};
	
	Class<? extends Enum<?>> enumClass();
	
	Class<? extends Payload>[] payload() default {};
	
	

}
