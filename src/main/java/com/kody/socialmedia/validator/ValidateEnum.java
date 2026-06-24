package com.kody.socialmedia.validator;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class ValidateEnum implements ConstraintValidator<ValidEnum, String>{
	
	List<String> values;
	@Override
	public void initialize(ValidEnum constraintAnnotation) {
		values = Stream.of(constraintAnnotation.enumClass().getEnumConstants())
				.map(Enum::name)
				.collect(Collectors.toList());
	}
	

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		// TODO Auto-generated method stub
		
		if(value == null || value.isEmpty())
			return true;
			
		return values.contains(value.toString());
	}

}
