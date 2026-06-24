package com.kody.socialmedia.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kody.socialmedia.entity.Post;


@Repository
public interface PostRepository extends JpaRepository<Post, Long>{

	Optional<Post> findByPublicId(UUID publicId);
	
	Page<Post> findAllByUserId(Long id, Pageable page);
}
