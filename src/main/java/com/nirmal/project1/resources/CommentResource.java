package com.nirmal.project1.resources;

import java.util.List;

import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;

import com.nirmal.project1.annotation.Secured;
import com.nirmal.project1.model.Comment;
import com.nirmal.project1.userservice.CommentService;

@Secured
@Path("/")
public class CommentResource {
	
	/*
	 * private Long userId; private String userName;
	 * 
	 * public CommentResource(Long userId, String userName) { this.userId=userId;
	 * this.userName=userName; }
	 */

	CommentService cs=new CommentService();
	
	@Secured
	@GET
	public Response getAllComment(@PathParam("postId") Long postId) {
		List<Comment> l=cs.getCommentData(postId);
		return Response.ok(l).build();
		}
	
	@Secured
	@GET
	@Path("/usercomment")
	public Response getAllUserComment(@Context ContainerRequestContext requestContext,@PathParam("postId") Long postId) {
		Long userId=(Long) requestContext.getProperty("userId");
		List<Comment> l=cs.getUserCommentData(postId,userId);
		return Response.ok(l).build();
		}
	
	@Secured
	@POST
	public Response postComment(@Context ContainerRequestContext requestContext,@PathParam("postId") Long postId,Comment comment){
		Long userId=(Long) requestContext.getProperty("userId");
		String userName=(String) requestContext.getProperty("userName");
		System.out.print("working1"); 
		System.out.print(userId);
		cs.createComment(userId,userName,postId,comment);
		 
		return Response.ok("{\"message\":\"comment posted successfully\"}").build();
	}
	
	@Secured
	@PUT
	@Path("/{commentId}")
	public Response putComment(@PathParam("commentId") Long commentId,Comment comment) {
		cs.updateComment(commentId,comment);
		return Response.ok("{\"message\":\"comment updated successfully\"}").build();
	}
	
	@Secured
	@DELETE
	@Path("/{commentId}")
	public Response deleteComment(@PathParam("commentId") Long commentId) {
		cs.commentDelete(commentId);
		return Response.ok("{\"message\":\"comment Deleted successfully\"}").build();
	}
}
