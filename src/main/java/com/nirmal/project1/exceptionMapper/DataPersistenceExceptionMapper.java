package com.nirmal.project1.exceptionMapper;

import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import com.nirmal.project1.errormessages.ErrorMessage;
import com.nirmal.project1.exception.DataPersistenceException;

@Provider
public class DataPersistenceExceptionMapper implements ExceptionMapper<DataPersistenceException> {

	@Override
	public Response toResponse(DataPersistenceException exception) {
		ErrorMessage errorMessage=new ErrorMessage(exception.getMessage());
		return Response.status(Status.NOT_MODIFIED).entity(errorMessage).build();
	}

}
