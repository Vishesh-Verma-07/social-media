package com.kody.socialmedia.controller;

import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kody.socialmedia.dto.comment.CommentRequestDTO;
import com.kody.socialmedia.dto.comment.CommentResponseDTO;
import com.kody.socialmedia.dto.comment.CommentUpdateDTO;
import com.kody.socialmedia.genericResponse.ApiResponse;
import com.kody.socialmedia.genericResponse.PageResponse;
import com.kody.socialmedia.service.CommentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/comment")
public class CommentController {

	private final CommentService commentService;
	
	@PostMapping()
	public ResponseEntity<ApiResponse<CommentResponseDTO>> create(@Valid @RequestBody CommentRequestDTO dto){
		return ResponseEntity.ok(ApiResponse.successResponse(
				commentService.create(dto), 
				"comment created successfully", 
				HttpStatus.CREATED
				));
	}
	
	@GetMapping("/list")
	public ResponseEntity<PageResponse<CommentResponseDTO>> getAll(
			   @RequestParam(defaultValue = "0")
	           int page,

	           @RequestParam(defaultValue = "10")
	           int size
			){
		
        Pageable pageable = PageRequest.of(page, size);
		return ResponseEntity.ok(PageResponse.paged(
				commentService.getAll(pageable), 
				"all comments fetched successfully"
				));	
	}
	
	@GetMapping("/{publicId}")
	public ResponseEntity<ApiResponse<CommentResponseDTO>> getById(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				commentService.getById(publicId), 
				"comment fetched successfully", 
				HttpStatus.OK
				));
		
	}
	
	@PostMapping("/update")
	public ResponseEntity<ApiResponse<CommentResponseDTO>> update(
			@Valid @RequestBody CommentUpdateDTO dto
			){
		return ResponseEntity.ok(ApiResponse.successResponse(
				commentService.update(dto), 
				"comment updated successfully", 
				HttpStatus.OK
				));
	}
	

	@PutMapping("/{publicId}")
	public ResponseEntity<ApiResponse<CommentResponseDTO>> softDelete(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				commentService.softDelete(publicId), 
				"comment deleted successfully", 
				HttpStatus.OK
				));
		
	}
}
