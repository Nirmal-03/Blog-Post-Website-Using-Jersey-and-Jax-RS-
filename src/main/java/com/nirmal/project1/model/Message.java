package com.nirmal.project1.model;

import java.util.HashMap;
import java.util.Map;

public class Message {

	private Long postId;
	private String post;
	private Long author;
	private String postAuthor;
	private Map<Long,Comment> comments=new HashMap<>();
	
	public Message() {}
	
	public Message(String post,String postAuthor) {
		this.post=post;
		this.postAuthor=postAuthor;
	}
	
	public Message(long postId,String post,long author,String postAuthor) {
		this.postId=postId;
		this.post=post;
		this.author=author;
		this.postAuthor=postAuthor;
	}

	public Long getPostId() {
		return postId;
	}

	public void setPostId(Long postId) {
		this.postId = postId;
	}

	public String getPost() {
		return post;
	}

	public void setPost(String post) {
		this.post = post;
	}

	public Long getAuthor() {
		return author;
	}

	public void setAuthor(Long author) {
		this.author = author;
	}

	public Map<Long, Comment> getComments() {
		return comments;
	}

	public void setComments(Map<Long, Comment> comments) {
		this.comments = comments;
	}

	public String getPostAuthor() {
		return postAuthor;
	}

	public void setPostAuthor(String postAuthor) {
		this.postAuthor = postAuthor;
	}
	
}
