package com.kody.socialmedia.serviceImpl;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kody.socialmedia.dto.like.LikeRequestDTO;
import com.kody.socialmedia.dto.like.LikeResponseDTO;
import com.kody.socialmedia.entity.Like;
import com.kody.socialmedia.entity.Post;
import com.kody.socialmedia.entity.User;
import com.kody.socialmedia.exception.ResourceNotFoundException;
import com.kody.socialmedia.mapper.LikeMapper;
import com.kody.socialmedia.repository.LikeRepository;
import com.kody.socialmedia.repository.PostRepository;
import com.kody.socialmedia.repository.UserRepository;
import com.kody.socialmedia.service.LikeService;

import lombok.RequiredArgsConstructor;

import com.kody.socialmedia.exception.DuplicateResourceException;


@Service
@RequiredArgsConstructor
public class LikeServiceImpl implements LikeService{

	private final UserRepository userRepo;
	private final PostRepository postRepo;
	private final LikeRepository likeRepo;
	private final LikeMapper mapper;
	
	
	@Override
	public LikeResponseDTO create(LikeRequestDTO dto) {
		

		User user = userRepo.findByPublicId(dto.getUserPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		Post post = postRepo.findByPublicId(dto.getPostPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("post for this id not found"));
		
		Boolean exist = likeRepo.existsByUserIdAndPostId(user.getId(), post.getId());
		
		if(exist) {
			throw new DuplicateResourceException("post is already liked by user");
		}
		
		post.setLikeCount(post.getLikeCount() + 1);
		post = postRepo.save(post);
		
		Like like = mapper.toEntity(dto);
		like.setUser(user);
		like.setPost(post);
		like.setPublicId(UUID.randomUUID());
		
		like = likeRepo.save(like);
		
		return mapper.toDto(like);
	}

	@Override
	public Page<LikeResponseDTO> getAll(Pageable page) {

		Page<Like> likes = likeRepo.findAll(page);
		
		return likes.map(mapper::toDto);
	}


	@Override
	public LikeResponseDTO softDelete(UUID publicId) {

		Like like = likeRepo.findByPublicId(publicId)
						.orElseThrow(() -> new ResourceNotFoundException("like not found"));
		
		Post post = like.getPost();
		post.setLikeCount(post.getLikeCount() - 1);
		post = postRepo.save(post);
		
		like.markDeleted();
		like = likeRepo.save(like);
		
		return mapper.toDto(like);
	}

}
