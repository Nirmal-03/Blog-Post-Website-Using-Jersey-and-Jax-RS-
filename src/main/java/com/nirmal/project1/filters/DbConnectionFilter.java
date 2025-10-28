package com.nirmal.project1.filters;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;

import com.nirmal.project1.dbConnectionManager.ConnectionManager;
import com.nirmal.project1.util.DbConnection;

@Provider
public class DbConnectionFilter implements ContainerRequestFilter,ContainerResponseFilter{

	
	@Override
	public void filter(ContainerRequestContext requestContext, ContainerResponseContext responseContext)
			throws IOException {
		// TODO Auto-generated method stub
		Connection conn = ConnectionManager.getConnection();
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }finally {
            	ConnectionManager.removeConnection();
            }
        }
		
		
	}

	@Override
	public void filter(ContainerRequestContext requestContext) throws IOException {
		// TODO Auto-generated method stub
            try {
                Connection conn = DbConnection.getConnection();
                ConnectionManager.setConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
                requestContext.abortWith(
                    Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                        .entity("{\"message\":\"Unable to create DB connection\"}")
                        .build()
                );
            }
		
	}

}
