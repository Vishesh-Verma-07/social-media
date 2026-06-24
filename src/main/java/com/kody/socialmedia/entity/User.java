package com.kody.socialmedia.entity;

import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.SQLRestriction;

import com.kody.socialmedia.enums.UserStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@SQLRestriction(value = "is_deleted = false")
public class User extends BaseEntity {/**
	 * 
	 */
	private static final long serialVersionUID = -671350821248207333L;
	
	//first name
	// last name 
	// email unique 
	//number unique 
	//username unique 
	//password 
	//profilephoto 
	//bio
	//list of comments join karke one to many
	//list of post join karke one to many
	//list of likes join karke one to many
	//status
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long id;
	
	@Column(name = "public_id", nullable = false, unique = true)
	private UUID publicId;
	
	@Column(name = "first_name", nullable = false)
	private String firstName;
	
	@Column(name = "last_name")
	private String lastName;
	
	@Column(name = "email", nullable = false)
	private String email;
	
	@Column(name = "mobile_number", nullable = false, unique = true)
	private String mobileNumber;
	
	@Column(name = "username", nullable = false, unique = true)
	private String username;
	
	@Column(name = "password")
	private String password;
	
	@Column(name = "bio")
	private String bio;
	
	@Column(name = "status")
	@Enumerated(EnumType.STRING)
	private UserStatus status;
	
	@Column(name = "comments")
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	List<Comment> comments;
	
	@Column(name = "posts")
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	List<Post> posts;
	
	@Column(name = "likes")
	@OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
	List<Like> likes;
	
}
