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

import com.kody.socialmedia.dto.like.LikeRequestDTO;
import com.kody.socialmedia.dto.like.LikeResponseDTO;
import com.kody.socialmedia.genericResponse.ApiResponse;
import com.kody.socialmedia.genericResponse.PageResponse;
import com.kody.socialmedia.service.LikeService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/like")
public class LikeController {

private final LikeService likeService;
	
	@PostMapping()
	public ResponseEntity<ApiResponse<LikeResponseDTO>> create(@Valid @RequestBody LikeRequestDTO dto){
		return ResponseEntity.ok(ApiResponse.successResponse(
				likeService.create(dto), 
				"like created successfully", 
				HttpStatus.CREATED
				));
	}
	
	@GetMapping("/list")
	public ResponseEntity<PageResponse<LikeResponseDTO>> getAll(
			   @RequestParam(defaultValue = "0")
	           int page,

	           @RequestParam(defaultValue = "10")
	           int size
			){
		
        Pageable pageable = PageRequest.of(page, size);
		return ResponseEntity.ok(PageResponse.paged(
				likeService.getAll(pageable), 
				"all likes fetched successfully"
				));	
	}
	
	

	@PutMapping("/{publicId}")
	public ResponseEntity<ApiResponse<LikeResponseDTO>> softDelete(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				likeService.softDelete(publicId), 
				"like deleted successfully", 
				HttpStatus.OK
				));
		
	}
}
