package com.nirmal.project1.resources;


import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
/*import javax.ws.rs.core.NewCookie;*/
import javax.ws.rs.core.Response;

import com.nirmal.project1.exception.DataNotFoundException;
/*import com.nirmal.project1.exception.UserAlreadyExistException;*/
import com.nirmal.project1.model.User;
/*import com.nirmal.project1.sessionManager.SessionManager;*/
import com.nirmal.project1.userservice.UserService;
import com.nirmal.project1.util.JwtUtil;

@Path("/auth")
@Produces("application/json")
@Consumes("application/json")
public class MyResource {
	
	
	private UserService us=new UserService();
	
	@POST
	@Path("/signup")
	public Response signup(User user) {
		System.out.print("works");
		/* try { */
			us.registerUser(user);
			return Response.ok("{\"message\":\"user registered successfully\"}").build();
		/*}
		catch(UserAlreadyExistException e) {
			return Response.status(Response.Status.BAD_REQUEST).entity("{\"message\":\"user already exists\"}").build();
		}catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("{\"message\":\"Something went wrong\"}").build();
        }*/
	}
	
	@POST
	@Path("/login")
	@Produces("application/json")
	@Consumes("application/json")
	public Response login(User user) {
		try {
			User response=us.loginUser(user);
			/*
			 * String sessionId = SessionManager.createSession(response.getId()); // store
			 * userId NewCookie cookie = new NewCookie( "SESSION_ID", sessionId, "/", //
			 * path null, // domain "Session ID", 3600, // expiry in seconds false // secure
			 * (set true for HTTPS) );
			 */
            /* .cookie(cookie) */
		if(response==null) {
			return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"message\":\"Invalid credentials\"}")
                    .build();
			
		}
		String token = JwtUtil.generateToken(response.getId()); // 101 is example userId
        return Response.ok("{\"token\":\"" + token + "\"}").build();
		}catch (DataNotFoundException e) {
            return Response.status(Response.Status.UNAUTHORIZED).entity("{\"message\":\"" + e.getMessage() + "\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("{\"message\":\"Something went wrong\"}").build();
        }

        
	}
}
