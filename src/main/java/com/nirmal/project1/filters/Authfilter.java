package com.nirmal.project1.filters;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
/*import javax.ws.rs.core.Cookie;*/
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;

import com.nirmal.project1.annotation.Secured;
import com.nirmal.project1.dbConnectionManager.ConnectionManager;
import com.nirmal.project1.model.User;
/*import com.nirmal.project1.sessionManager.SessionManager;*/
import com.nirmal.project1.userservice.UserService;
import com.nirmal.project1.util.DbConnection;
import com.nirmal.project1.util.JwtUtil;

@Secured
@Provider
public class Authfilter implements ContainerRequestFilter,ContainerResponseFilter {
	
	private UserService us=new UserService();

	@Override
	public void filter(ContainerRequestContext requestContext) throws IOException {
		Connection conn = null;
		User user=null;
		try {
			conn = DbConnection.getConnection();
			ConnectionManager.setConnection(conn);
			/* Cookie sessionCookie = requestContext.getCookies().get("SESSION_ID"); */

			/*
			 * if (sessionCookie == null) { abort(requestContext, "Missing session cookie");
			 * return; }
			 * 
			 * String userId =
			 * SessionManager.getUserIdFromSession(sessionCookie.getValue()); long userid =
			 * Long.parseLong(userId);
			 * 
			 * if (userId == null) { abort(requestContext, "Invalid or expired session");
			 * return; }
			 */

	        // Attach user info to context

			
			String authHeader = requestContext.getHeaderString("Authorization");

	        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
	            requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED)
	                    .entity("{\"message\":\"Authorization header missing\"}").build());
	            return;
	        }

	        String token = authHeader.substring("Bearer ".length()).trim();

	        if (!JwtUtil.validateToken(token)) {
	            requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED)
	                    .entity("{\"message\":\"Invalid or expired token\"}").build());
	            return;
	        }

	        Long userId = JwtUtil.extractUserId(token);
	        user=us.getUser(userId);
	        requestContext.setProperty("userId", user.getId());
			requestContext.setProperty("userName", user.getName());
		try {
			 us.loginUser(new User(user.getEmail(),user.getPassword()));
        } catch (Exception e) {
            requestContext.abortWith(
                Response.status(Response.Status.UNAUTHORIZED)
                        .entity("{\"message\":\"Invalid credentials\"}")
                        .build()
            );
        } 
		
		requestContext.setProperty("userName", user.getName());
		}catch (SQLException e) {
        	e.printStackTrace();
        		requestContext.abortWith(
        				Response.status(Response.Status.INTERNAL_SERVER_ERROR)
        				.entity("{\"message\":\"Database error\"}")
        				.build()
        );
    }
		
	}

	/*
	 * private void abort(ContainerRequestContext ctx, String msg) {
	 * ctx.abortWith(Response.status(Response.Status.UNAUTHORIZED)
	 * .entity("{\"message\":\"" + msg + "\"}") .build()); }
	 */
	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext)
			throws IOException {
		// TODO Auto-generated method stub
		Connection conn=ConnectionManager.getConnection();
		if (conn!=null) {
			try {
				conn.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
				ConnectionManager.removeConnection();
			}
		}
		
	}

}
