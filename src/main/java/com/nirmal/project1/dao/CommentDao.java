package com.nirmal.project1.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import com.nirmal.project1.dbConnectionManager.ConnectionManager;
import com.nirmal.project1.model.Comment;

public class CommentDao {

	public Map<Long, Comment> commentData(Long postId) {
		Map<Long, Comment> l = new HashMap<>();
		try {
			Connection conn = ConnectionManager.getConnection();
			String query = "select * from comments where postId=?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setLong(1, postId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Long commentId = rs.getLong("commentId");
				String comment = rs.getString("comment");
				Long author = rs.getLong("author");
				Long postid = rs.getLong("postId");
				String authorName = rs.getString("authorName");
				l.put(commentId, new Comment(commentId, comment, author, postid, authorName));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
	
	public Map<Long, Comment> userCommentData(Long postId,Long userId) {
		Map<Long, Comment> l = new HashMap<>();
		try {
			Connection conn = ConnectionManager.getConnection();
			String query = "select * from comments where postId=? and author=?";
			PreparedStatement ps = conn.prepareStatement(query);
			ps.setLong(1, postId);
			ps.setLong(2, userId);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				Long commentId = rs.getLong("commentId");
				String comment = rs.getString("comment");
				Long author = rs.getLong("author");
				Long postid = rs.getLong("postId");
				String authorName = rs.getString("authorName");
				l.put(commentId, new Comment(commentId, comment, author, postid, authorName));
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return l;
	}

	public void createCommentData(Long userId,String userName, Long postId, Comment comment) {
		
		  try { 
			  Connection conn=ConnectionManager.getConnection();
			  String query="insert into comments (comment,author,postId,authorName) values (?,?,?,?)";
			  PreparedStatement ps1=conn.prepareStatement(query);
			  ps1.setString(1, comment.getComment());
			  ps1.setLong(2, userId);
			  ps1.setLong(3, postId);
			  ps1.setString(4, userName);
			  ps1.executeUpdate();
		  }catch(SQLException e) { 
			  e.printStackTrace();
			  }
		 
	}
	
	public void updateCommentData(Long commentId, Comment comment) {
		
		  try { 
			  Connection conn=ConnectionManager.getConnection();
			  String query="update comments set comment=? where commentId=?";
			  PreparedStatement ps1=conn.prepareStatement(query);
			  ps1.setString(1, comment.getComment());
			  ps1.setLong(2, commentId);
			  ps1.executeUpdate();
		  }catch(SQLException e) { 
			  e.printStackTrace();
			  }
		 
	}
	
	public void deleteCommentData(Long commentId) {
		
		  try { 
			  Connection conn=ConnectionManager.getConnection();
			  String query="delete from comments where commentId=?";
			  PreparedStatement ps1=conn.prepareStatement(query);
			  ps1.setLong(1, commentId);
			  ps1.executeUpdate();
		  }catch(SQLException e) { 
			  e.printStackTrace();
			  }
		 
	}
}
