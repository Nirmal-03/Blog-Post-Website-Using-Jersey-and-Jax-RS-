package com.nirmal.project1.userservice;


import com.nirmal.project1.dao.UserDao;
import com.nirmal.project1.exception.DataNotFoundException;
import com.nirmal.project1.exception.UserAlreadyExistException;
import com.nirmal.project1.model.User;

public class UserService {

	private UserDao dao=new UserDao();
	
	public void registerUser(User user) {
		try {
			dao.checkUser(user.getEmail());
			throw new UserAlreadyExistException("User already exists with email: " + user.getEmail());
		}
		catch(DataNotFoundException e) {
			dao.saveUser(user);
		}
	}
	
	public User loginUser(User user) {
		return dao.validateUser(user);
	}
	
	
	  public User getUser(Long userId) { return
	  dao.getCurrentUser(userId); }
	 
}
