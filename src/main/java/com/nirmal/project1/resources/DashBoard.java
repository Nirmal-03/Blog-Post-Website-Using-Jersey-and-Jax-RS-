package com.nirmal.project1.resources;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;

import com.nirmal.project1.annotation.Secured;
import com.nirmal.project1.model.Message;
import com.nirmal.project1.userservice.PostService;

@Secured
@Path("/dash")
@Produces("application/json")
@Consumes("application/json")
public class DashBoard {

	PostService ms=new PostService();
	
	@GET
	public Response getAllMessage() {
		List<Message> message=ms.allMessage();
		return Response.ok(message).build();
	}
	
	@Secured
	@GET
	@Path("/post")
	public Response getUserPost(@Context ContainerRequestContext requestContext) {
		Long userId=(Long) requestContext.getProperty("userId");
		List<Message> message=ms.userAllMessage(userId);
		return Response.ok(message).build();
	}
	
	@Secured
	@POST
	@Path("/post")
	public Response postMessage(@Context ContainerRequestContext requestContext,Message message) {
		Long userId=(Long) requestContext.getProperty("userId");
		ms.postMessageData(userId,message);
		return Response.ok("{\"message\":\"message posted successfully\"}").build();
	}
	
	@Secured
	@PUT
	@Path("/post/{postId}")
	public Response updateMessage(@Context ContainerRequestContext requestContext,@PathParam("postId") Long postId,Message message) {
		Long userId=(Long) requestContext.getProperty("userId");
		ms.updateMessageData(userId,postId,message);
		return Response.ok("{\"message\":\"your message is updated\"}").build();
	}
	
	@Secured
	@DELETE
	@Path("/post/{postId}")
	public Response deleteMessage(@Context ContainerRequestContext requestContext,@PathParam("postId") Long postId) {
		Long userId=(Long) requestContext.getProperty("userId");
		ms.deleteMessageData(userId,postId);
		return Response.ok("{\"message\":\"deleted successfully\"}").build();
	}
	
	/* {userId}/ */
	
	@Path("/post/{postId}/comments") 
	public CommentResource commentResource(){
		
		return new CommentResource();
	 }
	 
	
}
