package com.kody.socialmedia.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kody.socialmedia.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long>{
	
	Optional<Comment> findByPublicId(UUID publicId);

}
