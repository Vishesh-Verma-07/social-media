package com.kody.socialmedia.controller;


import java.io.IOException;
import java.util.UUID;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kody.socialmedia.dto.post.PostRequestDTO;
import com.kody.socialmedia.dto.post.PostResponseDTO;
import com.kody.socialmedia.dto.post.PostResponseWithCommentsDTO;
import com.kody.socialmedia.genericResponse.ApiResponse;
import com.kody.socialmedia.genericResponse.PageResponse;
import com.kody.socialmedia.service.PostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/post")
public class PostController {
	
	private final PostService postService;
	
	/**
	 * 
	 * @param dto
	 * @param content
	 * @return
	 * @throws IOException
	 */
	@PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ApiResponse<PostResponseDTO>> create(
						@RequestPart("post") PostRequestDTO dto,
						@RequestPart(value = "content", required = false) MultipartFile content
						
				) throws IOException{
		
		return ResponseEntity.ok(ApiResponse.
						<PostResponseDTO>successResponse(
								postService.create(dto, content),
								"post created successfully", 
								HttpStatus.CREATED
						) );
		
	}
	
	/**
	 * 
	 * @param page
	 * @param size
	 * @return
	 */
	@GetMapping("/list")
	public ResponseEntity<PageResponse<PostResponseDTO>> getAll(
			   @RequestParam(defaultValue = "0")
	           int page,

	           @RequestParam(defaultValue = "10")
	           int size
			){
		
        Pageable pageable = PageRequest.of(page, size);
		return ResponseEntity.ok(PageResponse.paged(
				postService.getAll(pageable), 
				"all posts fetched successfully"
				));	
	}
	
	/**
	 * 
	 * @param publicId
	 * @return
	 */
	@GetMapping("/{publicId}")
	public ResponseEntity<ApiResponse<PostResponseDTO>> getById(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				postService.getById(publicId), 
				"post fetched successfully", 
				HttpStatus.OK
				));
		
	}
	
	/**
	 * 
	 * @param publicId
	 * @return
	 */
	@GetMapping("/withComments/{publicId}")
	public ResponseEntity<ApiResponse<PostResponseWithCommentsDTO>> getByIdWithComments(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				postService.getPostByIdWithComments(publicId), 
				"post fetched successfully", 
				HttpStatus.OK
				));
		
	}
	
	/**
	 * 
	 * @param dto
	 * @param publicId
	 * @param content
	 * @return
	 * @throws IOException
	 */
	@PostMapping(value = "/{publicId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<ApiResponse<PostResponseDTO>> update(
			@RequestPart("post") PostRequestDTO dto,
			@PathVariable UUID publicId,
			@RequestPart(value = "content", required = false) MultipartFile content
			) throws IOException{
		return ResponseEntity.ok(ApiResponse.successResponse(
				postService.update(dto, publicId, content), 
				"post updated successfully", 
				HttpStatus.OK
				));
	}
	

	/**
	 * 
	 * @param publicId
	 * @return
	 */
	@PutMapping("/{publicId}")
	public ResponseEntity<ApiResponse<PostResponseDTO>> softDelete(@PathVariable UUID publicId){
		
		return ResponseEntity.ok(ApiResponse.successResponse(
				postService.softDelete(publicId), 
				"post deleted successfully", 
				HttpStatus.OK
				));
		
	}

	/**
	 * 
	 * @param publicId
	 * @param page
	 * @param size
	 * @return
	 */
	@GetMapping("/listAllByUser/{publicId}")
	public ResponseEntity<PageResponse<PostResponseDTO>> getAllForUser(
		       @PathVariable UUID publicId,
			   @RequestParam(defaultValue = "0")
	           int page,

	           @RequestParam(defaultValue = "10")
	           int size
			){
		
        Pageable pageable = PageRequest.of(page, size);
		return ResponseEntity.ok(PageResponse.paged(
				postService.getAllPostByUser(publicId, pageable), 
				"all posts fetched successfully"
				));	
	}

}


