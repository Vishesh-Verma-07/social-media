package com.kody.socialmedia.dto.user;

import com.kody.socialmedia.enums.UserStatus;
import com.kody.socialmedia.validator.ValidEnum;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class StatusChangeDTO {
	
	@NotNull
	@ValidEnum(enumClass = UserStatus.class)
	private UserStatus status;
}
