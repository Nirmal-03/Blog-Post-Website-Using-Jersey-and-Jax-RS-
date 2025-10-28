package com.nirmal.project1.userservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.nirmal.project1.dao.CommentDao;
import com.nirmal.project1.model.Comment;


public class CommentService {

	CommentDao cd=new CommentDao();

	public List<Comment> getCommentData(Long postId){
		Map<Long,Comment> l=cd.commentData(postId);
		return new ArrayList<>(l.values());
	}
	
	public List<Comment> getUserCommentData(Long postId,Long userId){
		Map<Long,Comment> l=cd.userCommentData(postId,userId);
		return new ArrayList<>(l.values());
	}
	
	public void createComment(Long userId,String userName,Long postId,Comment comment) {
		cd.createCommentData(userId,userName,postId,comment);
	}
	
	public void updateComment(Long commentId,Comment comment) {
		cd.updateCommentData(commentId,comment);
	}
	
	public void commentDelete(Long commentId) {
		cd.deleteCommentData(commentId);
	}
}
