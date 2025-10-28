package com.nirmal.project1.model;

public class Comment {

	private Long commentId;
	private String comment;
	private Long author;
	private Long postId;
	private String authorName;
	
	public Comment() {}
	
	public Comment(String comment) {
		this.comment=comment;
	}
	
	public Comment(Long commentId,String comment,Long author,Long postId,String authorName) {
		this.commentId=commentId;
		this.comment=comment;
		this.author=author;
		this.postId=postId;
		this.authorName=authorName;
	}

	public Long getCommentId() {
		return commentId;
	}

	public void setCommentId(Long commentId) {
		this.commentId = commentId;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Long getAuthor() {
		return author;
	}

	public void setAuthor(Long author) {
		this.author = author;
	}

	public Long getPostId() {
		return postId;
	}

	public void setPostId(Long postId) {
		this.postId = postId;
	}

	public String getAuthorName() {
		return authorName;
	}

	public void setAuthorName(String authorName) {
		this.authorName = authorName;
	}
	
	
}
