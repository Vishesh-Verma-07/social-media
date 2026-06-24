package com.kody.socialmedia.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kody.socialmedia.entity.Like;


@Repository
public interface LikeRepository extends JpaRepository<Like, Long>{

	Optional<Like> findByPublicId(UUID publicId);

	Boolean existsByUserIdAndPostId(Long userId, Long postId);
}
