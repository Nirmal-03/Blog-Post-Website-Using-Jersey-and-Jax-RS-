package com.nirmal.project1.userservice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.nirmal.project1.dao.MessageDao;
import com.nirmal.project1.model.Message;


public class PostService {
	
	MessageDao  md=new MessageDao();

	public List<Message> allMessage() {
		
		Map<Long,Message> result=md.retriveAllMessage();
		return new ArrayList<>(result.values());
	}
	
	public List<Message> userAllMessage(Long userId){
		return md.retriveUserMessage(userId);
	}
	
	public void postMessageData(long userId,Message message) {
		md.messagePost(userId,message);	
		}
	
	public void updateMessageData(Long userId,Long postId,Message message) {
		md.messageUpdate(userId,postId,message);
	}
	
	public void deleteMessageData(Long userId,Long postId) {
		md.messageDelete(userId,postId);
	}
}
