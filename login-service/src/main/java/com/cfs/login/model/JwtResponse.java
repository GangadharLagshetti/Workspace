package com.cfs.login.model;

import java.util.List;

public class JwtResponse {
	private String jwtToken;
	private String username;
    private List<String> screenRights; // Add this field if necessary

	public String getJwtToken() {
		return jwtToken;
	}
	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public List<String> getScreenRights() {
		return screenRights;
	}
	public void setScreenRights(List<String> screenRights) {
		this.screenRights = screenRights;
	}
	@Override
	public String toString() {
		return "JwtResponse [jwtToken=" + jwtToken + ", username=" + username + "]";
	}
	public JwtResponse(String jwtToken, String username) {
		super();
		this.jwtToken = jwtToken;
		this.username = username;
	}
	public JwtResponse(String jwtToken, String username, List<String> screenRights) {
		super();
		this.jwtToken = jwtToken;
		this.username = username;
        this.screenRights = screenRights;
	}
	public JwtResponse() {
		super();
	}
	public static Object builder() {
		// TODO Auto-generated method stub
		return null;
	}
	
}
