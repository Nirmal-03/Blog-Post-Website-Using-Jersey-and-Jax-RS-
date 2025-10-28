package com.nirmal.project1.dao;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.nirmal.project1.dbConnectionManager.ConnectionManager;
import com.nirmal.project1.exception.DataNotFoundException;
import com.nirmal.project1.model.User;

public class UserDao {

	public User checkUser(String email) {
		try{
			Connection conn=ConnectionManager.getConnection();
			String sql="select * from users where email=?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1, email);
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {
				return new User(rs.getLong("id"),rs.getString("name"),rs.getString("email"),rs.getString("password"));
			}
			else {
				throw new DataNotFoundException("User Not Found");
			}
		}
		catch(SQLException e){
			throw new RuntimeException(e);
		}
	}
	
	public void saveUser(User user) {
		try{
			Connection conn=ConnectionManager.getConnection();
			String sql="insert into users (name,email,password) values (?,?,?)";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			int row=ps.executeUpdate();
			System.out.print("working");
			if (row<=0) {
				throw new RuntimeException("Failed to insert User");
			}
		}
		catch(SQLException e) {
			throw new RuntimeException(e);
		}
	}
	
	public User validateUser(User user){
		User userData=null;
		try{
			Connection conn=ConnectionManager.getConnection();
			String sql="select * from users where email=? and password=? ";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1,user.getEmail());
			ps.setString(2,user.getPassword());
			ResultSet rs=ps.executeQuery();
			if(!rs.next()) {
				throw new DataNotFoundException("User Not Found");
			}
			userData=new User(rs.getLong("id"),rs.getString("name"),rs.getString("email"),rs.getString("password"));
		}
		catch(SQLException e) {
			throw new RuntimeException(e);
		}
		
		return userData;
	}
	
	public User getCurrentUser(Long userId) {
		User user=null;
		try {
			Connection conn=ConnectionManager.getConnection();
			String sql="select * from users where id=? ";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setLong(1,userId);
			ResultSet rs=ps.executeQuery();
			if (rs.next()) {
				user=new User(rs.getLong("id"),rs.getString("name"),rs.getString("email"),rs.getString("password"));
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return user;
		}
}
