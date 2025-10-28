package com.nirmal.project1.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.nirmal.project1.dbConnectionManager.ConnectionManager;
import com.nirmal.project1.exception.DataPersistenceException;
import com.nirmal.project1.model.Comment;
import com.nirmal.project1.model.Message;


public class MessageDao {
	
	CommentDao cd=new CommentDao();

	public Map<Long,Message> retriveAllMessage(){
		Map<Long,Message> l=new HashMap<>();
		
		try {
			Connection conn=ConnectionManager.getConnection();
			String query="select * from posts";
			PreparedStatement ps=conn.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				long id=rs.getLong("postId");
				String message=rs.getString("post");
				long author=rs.getLong("author");
				String postAuthor=rs.getString("postAuthor");
				Message msg=new Message(id,message,author,postAuthor);
				Map<Long,Comment> cmt=cd.commentData(msg.getPostId());
				msg.setComments(cmt);
				l.put(id,msg);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
	
	public List<Message> retriveUserMessage(Long userId) {
		List<Message> l=new ArrayList<>();
		
		try {
			Connection conn=ConnectionManager.getConnection();
			String query="select * from posts where author=?";
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setLong(1, userId);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				long id=rs.getLong("postId");
				String message=rs.getString("post");
				long author=rs.getLong("author");
				String postAuthor=rs.getString("postAuthor");
				Message msg=new Message(id,message,author,postAuthor);
				l.add(msg);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return l;
	}
	
	public void messagePost(long userId,Message message) {
		try {
			Connection conn=ConnectionManager.getConnection();
			String query="insert into posts (post,author,postAuthor) values (?,?,?)";
			PreparedStatement ps=conn.prepareStatement(query,Statement.RETURN_GENERATED_KEYS);
			ps.setString(1, message.getPost());
			ps.setLong(2, userId);
			ps.setString(3, message.getPostAuthor());
			int rows=ps.executeUpdate();
			if (rows==0) {
				throw new DataPersistenceException("Data is not Updated in DataBases");
			}
			ResultSet rs=ps.getGeneratedKeys();
			if (rs.next()) {
	            long generatedId = rs.getLong(1);
	            message.setPostId(generatedId);
	        }
			/*
			 * long generatedId=rs.getInt(1); message.setPostId(generatedId);
			 */
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void messageUpdate(Long userId,Long postId,Message message) {
		try {
			Connection conn=ConnectionManager.getConnection();
			String query="update posts set post=?,postAuthor=? where postId=? and author=?";
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setString(1, message.getPost());
			ps.setString(2, message.getPostAuthor());
			ps.setLong(3, postId);
			ps.setLong(4, userId);
			int rows=ps.executeUpdate();
			if (rows==0) {
				throw new DataPersistenceException("Data is not Updated in DataBases");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void messageDelete(Long userId,Long postId) {
		try {
			Connection conn=ConnectionManager.getConnection();
			String query="delete from posts where postId =? and author=?";
			PreparedStatement ps=conn.prepareStatement(query);
			ps.setLong(1,postId);
			ps.setLong(2, userId);
			int rows=ps.executeUpdate();
			if (rows==0) {
				throw new DataPersistenceException("Data is not Updated in DataBases");
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
}

