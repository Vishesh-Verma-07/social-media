package com.kody.socialmedia.entity;

import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.SQLRestriction;

import com.kody.socialmedia.enums.ContentType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "post")
@Getter
@Setter
@NoArgsConstructor
@SQLRestriction(value = "is_deleted = false")
public class Post extends BaseEntity{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1322276602630965668L;

	// user many to one 
	// like one to one
	// title 
	// List of content content //check karna hia kya hai image, video, audio
	// comment one to many
	// 
	
	//content k liye 2 apporach hai ya to 4 cheeze alag field me rakho 
	// ya to list me rakho 
	// ab list me ye hoga ki data type kya doge ? content? ni fir vahi baat ho jayegi
	
	
	//yaha pe content k liye apan ne na content type liya hai and url save ki
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long id;
	
	@Column(name = "public_id", nullable = false, unique = true)
	private UUID publicId;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "like_count")
	private Long likeCount = Long.valueOf(0);
	
	@Column(name = "total_comments")
	private Long totalComments = Long.valueOf(0);
	
	@Column(name = "content_type")
	private ContentType contentType;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "content_url")
	private String contentUrl;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_post"))
	private User user;
	
	@OneToMany(mappedBy = "post", fetch = FetchType.LAZY)
	private List<Like> likes;
	
	@OneToMany(mappedBy = "post", fetch = FetchType.LAZY)
	private List<Comment> comments;
	
	
}
