package com.nirmal.project1.exceptionMapper;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import com.nirmal.project1.errormessages.ErrorMessage;
import com.nirmal.project1.exception.UserAlreadyExistException;

@Provider
public class UserAlreadyExistExceptionMapper implements ExceptionMapper<UserAlreadyExistException> {

	@Override
	public Response toResponse(UserAlreadyExistException exception) {
		// TODO Auto-generated method stub
		ErrorMessage errorMessage=new ErrorMessage(exception.getMessage());
		return Response.status(Status.CONFLICT).entity(errorMessage).build();
	}

}
