package com.kody.socialmedia.serviceImpl;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kody.socialmedia.dto.post.PostRequestDTO;
import com.kody.socialmedia.dto.post.PostResponseDTO;
import com.kody.socialmedia.dto.post.PostResponseWithCommentsDTO;
import com.kody.socialmedia.entity.Post;
import com.kody.socialmedia.entity.User;
import com.kody.socialmedia.exception.ResourceNotFoundException;
import com.kody.socialmedia.mapper.PostMapper;
import com.kody.socialmedia.repository.PostRepository;
import com.kody.socialmedia.repository.UserRepository;
import com.kody.socialmedia.service.PostService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {

	private final PostRepository postRepo;
	private final UserRepository userRepo;
	private final PostMapper mapper;
	
	private final static String UPLOAD_DIR = "C:\\uploads";
	
	@Override
	public PostResponseDTO create(PostRequestDTO dto, MultipartFile content) throws IOException {
		
		
		User user = userRepo.findByPublicId(dto.getUserPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));

		Post post = mapper.toEntity(dto);
		
		if(content != null && !content.isEmpty()) {
			Path uploadPath = Paths.get(UPLOAD_DIR);
			
			if (!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}
			
			Path filePath = uploadPath.resolve(content.getOriginalFilename());
			content.transferTo(filePath.toFile());
			
			post.setContentUrl(filePath.getFileName().toString());
			
		}
		
		post.setUser(user);
		post.setPublicId(UUID.randomUUID());
		
		post = postRepo.save(post);
	
		return mapper.toDto(post);
	}

	@Override
	public Page<PostResponseDTO> getAll(Pageable page) {
		
		Page<Post> posts = postRepo.findAll(page);
		
		return posts.map(mapper::toDto);
	}

	@Override
	public PostResponseDTO getById(UUID publicId) {
		
		Post post = postRepo.findByPublicId(publicId)
						.orElseThrow(() -> new ResourceNotFoundException("this post not found"));
		
		return mapper.toDto(post);
	}

	@Override
	public PostResponseWithCommentsDTO getPostByIdWithComments(UUID publicId) {

		Post post = postRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("this post not found"));

		return mapper.toDtoWithNestedObject(post);
		
	}
	
	@Override
	public PostResponseDTO update(PostRequestDTO dto, UUID publicId, MultipartFile content) throws IOException {
		
		User user = userRepo.findByPublicId(dto.getUserPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));

		Post post = postRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("this post not found"));
		
		BeanUtils.copyProperties(dto, post);
		
		if(content != null && !content.isEmpty()) {
			Path uploadPath = Paths.get(UPLOAD_DIR);
			
			if (!Files.exists(uploadPath)) {
				Files.createDirectories(uploadPath);
			}
			
			Path filePath = uploadPath.resolve(content.getOriginalFilename());
			content.transferTo(filePath.toFile());
			
			post.setContentUrl(filePath.getFileName().toString());
			
		}
		
		
		post.setUser(user);		
		post = postRepo.save(post);
	
		return mapper.toDto(post);
	}


	@Override
	public PostResponseDTO softDelete(UUID publicId) {

		Post post = postRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("this post not found"));

		post.markDeleted();
		
		post = postRepo.save(post);
		
		return mapper.toDto(post);
	}

	@Override
	public Page<PostResponseDTO> getAllPostByUser(UUID userPublicId, Pageable page) {
		
		User user = userRepo.findByPublicId(userPublicId)
							.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		Page<Post> allPosts = postRepo.findAllByUserId(user.getId(), page);

		return allPosts.map(mapper::toDto);
	}


}
