package com.nirmal.project1.application;

import javax.ws.rs.ApplicationPath;

import org.glassfish.jersey.server.ResourceConfig;

@ApplicationPath("/myweb")
public class MyApplication extends ResourceConfig{

	public MyApplication() {
		packages("com.nirmal.project1");
		
	}
}
