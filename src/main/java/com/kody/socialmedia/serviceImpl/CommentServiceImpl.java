package com.kody.socialmedia.serviceImpl;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.kody.socialmedia.dto.comment.CommentRequestDTO;
import com.kody.socialmedia.dto.comment.CommentResponseDTO;
import com.kody.socialmedia.dto.comment.CommentUpdateDTO;
import com.kody.socialmedia.entity.Comment;
import com.kody.socialmedia.entity.Post;
import com.kody.socialmedia.entity.User;
import com.kody.socialmedia.exception.ResourceNotFoundException;
import com.kody.socialmedia.mapper.CommentMapper;
import com.kody.socialmedia.repository.CommentRepository;
import com.kody.socialmedia.repository.PostRepository;
import com.kody.socialmedia.repository.UserRepository;
import com.kody.socialmedia.service.CommentService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
	

	private final UserRepository userRepo;
	private final CommentRepository commentRepo;
	private final PostRepository postRepo;
	private final CommentMapper mapper;
	
	@Override
	@Transactional(rollbackOn = Throwable.class)
	public CommentResponseDTO create(CommentRequestDTO dto) {
		
		User user = userRepo.findByPublicId(dto.getUserPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("user for this id not found"));
		
		Post post = postRepo.findByPublicId(dto.getPostPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("this post not found"));
		
		Comment comment = mapper.toEntity(dto);
		
		
		comment.setUser(user);
		comment.setPost(post);
		comment.setPublicId(UUID.randomUUID());
		
		
		if(dto.getParentCommentPublicId() != null) {
			Comment parentComment = commentRepo.findByPublicId(dto.getParentCommentPublicId())
											.orElseThrow(() -> new ResourceNotFoundException("parent comment not found"));
			
			List<Comment> replies = parentComment.getReplies();
			replies.add(comment);
			parentComment.setReplies(replies);
			
			commentRepo.save(parentComment);
			
			comment.setParentComment(comment);
		}
		comment = commentRepo.save(comment);
		
		return mapper.toDto(comment);
	}

	@Override
	public Page<CommentResponseDTO> getAll(Pageable page) {
		Page<Comment> comments = commentRepo.findAll(page);
		
		return comments.map(mapper::toDto);
	}

	@Override
	public CommentResponseDTO getById(UUID publicId) {
		
		Comment comment = commentRepo.findByPublicId(publicId)
								.orElseThrow(() -> new ResourceNotFoundException("comment with this id not found"));
		return mapper.toDto(comment);
	}

	@Override
	public CommentResponseDTO update(CommentUpdateDTO dto) {
		
		Comment comment = commentRepo.findByPublicId(dto.getPublicId())
				.orElseThrow(() -> new ResourceNotFoundException("comment with this id not found"));
		
		comment.setContent(dto.getContent());
		
		comment = commentRepo.save(comment);
		
		return mapper.toDto(comment);
	}

	@Override
	public CommentResponseDTO softDelete(UUID publicId) {

		Comment comment = commentRepo.findByPublicId(publicId)
				.orElseThrow(() -> new ResourceNotFoundException("comment with this id not found"));
		
		comment.markDeleted();
		comment = commentRepo.save(comment);
		
		return mapper.toDto(comment);
	}

}
