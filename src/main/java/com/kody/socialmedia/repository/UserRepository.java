package com.kody.socialmedia.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kody.socialmedia.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long>{
	
	Boolean existsByUsername(String username);
	
	Boolean existsByEmail(String email);
	
	Boolean existsByMobileNumber(String mobileNumber);
	
	Optional<User> findByPublicId(UUID publicId);

	boolean existsByUsernameAndIdNot(String username, Long id);

	boolean existsByEmailAndIdNot(String email, Long id);

	boolean existsByMobileNumberAndIdNot(String mobileNumber, Long id);

}
