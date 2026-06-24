package com.kody.socialmedia.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.SQLRestriction;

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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "comments")
@Getter
@Setter
@NoArgsConstructor
@SQLRestriction(value = "is_deleted = false")
public class Comment extends BaseEntity{
	
	// content 
	// user many to one relation
	// post many to one 
	// option one to one for another comment 
	// comment ko like karna is advance time bacha to
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6349135485506122242L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id", nullable = false, unique = true)
	private Long id;
	
	@Column(name = "public_id", nullable = false, unique = true)
	private UUID publicId;
	
	@Column(name = "content", nullable = false)
	private String content;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id", nullable = false, foreignKey = @ForeignKey(name = "fk_user_comment"))
	private User user;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "post_id", nullable = false, foreignKey = @ForeignKey(name = "fk_post_comment"))
	private Post post;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "comment_id", foreignKey = @ForeignKey(name = "fk_parent_comment_comment"))
	private Comment parentComment;
	
	@OneToMany(mappedBy = "parentComment")
	List<Comment> replies = new ArrayList<>();
	
	

}
